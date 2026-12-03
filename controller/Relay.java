import java.io.BufferedInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.ServerSocket;
import java.net.Socket;
import java.nio.charset.StandardCharsets;

/**
 * Relay between the GNS3 web console and ONOS.
 *
 * GNS3 closes any connection that stays silent for 2 seconds. The ONOS web
 * interface keeps a WebSocket open, so the relay sends a ping on it every second.
 */
public class Relay {
    static final int LISTEN_PORT = 8080;
    static final int ONOS_PORT = 8181;
    static final int CLOSE_DELAY_MS = 500;
    static final byte[] PING = {(byte) 0x89, 0x00};

    public static void main(String[] args) throws IOException {
        // Reachable only from inside the container: GNS3 connects through 127.0.0.1.
        InetAddress loopback = InetAddress.getByName("127.0.0.1");
        try (ServerSocket server = new ServerSocket(LISTEN_PORT, 50, loopback)) {
            while (true) {
                Socket client = server.accept();
                startThread(() -> handle(client));
            }
        }
    }

    static void handle(Socket client) {
        try (client; Socket onos = new Socket()) {
            onos.connect(new InetSocketAddress("127.0.0.1", ONOS_PORT), 5000);
            InputStream fromClient = new BufferedInputStream(client.getInputStream());
            InputStream fromOnos = new BufferedInputStream(onos.getInputStream());
            OutputStream toClient = client.getOutputStream();
            OutputStream toOnos = onos.getOutputStream();

            String request = readHeader(fromClient);
            boolean webSocket = request.toLowerCase().contains("\r\nupgrade: websocket");
            if (!webSocket) {
                // One request per connection: GNS3 only accepts four at a time.
                request = request.replaceAll("(?i)\r\n(connection|keep-alive):[^\r]*", "")
                        .replaceFirst("\r\n\r\n$", "\r\nConnection: close\r\n\r\n");
            }
            toOnos.write(request.getBytes(StandardCharsets.ISO_8859_1));
            toOnos.flush();

            startThread(() -> {
                try {
                    copy(fromClient, toOnos);
                    if (!webSocket) {
                        return;
                    }
                } catch (IOException ignored) {
                    // The browser is gone.
                }
                close(onos);
            });

            if (webSocket) {
                String response = readHeader(fromOnos);
                toClient.write(response.getBytes(StandardCharsets.ISO_8859_1));
                toClient.flush();
                if (response.startsWith("HTTP/1.1 101")) {
                    relayFrames(new DataInputStream(fromOnos), toClient, client);
                    return;
                }
            }
            copy(fromOnos, toClient);
            // GNS3 drops the last bytes when the connection closes right after them.
            Thread.sleep(CLOSE_DELAY_MS);
        } catch (InterruptedException ignored) {
            Thread.currentThread().interrupt();
        } catch (IOException ignored) {
            // ONOS is not ready yet, or one of the two connections was closed.
        }
    }

    /** Copies whole frames, so that a ping is never inserted in the middle of a frame. */
    static void relayFrames(DataInputStream fromOnos, OutputStream toClient, Socket client)
            throws IOException {
        Object lock = new Object();
        startThread(() -> {
            try {
                while (!client.isClosed()) {
                    Thread.sleep(1000);
                    synchronized (lock) {
                        toClient.write(PING);
                        toClient.flush();
                    }
                }
            } catch (IOException | InterruptedException ignored) {
                close(client);
            }
        });
        byte[] buffer = new byte[8192];
        while (true) {
            int first = fromOnos.read();
            if (first < 0) {
                return;
            }
            int second = fromOnos.readUnsignedByte();
            ByteArrayOutputStream header = new ByteArrayOutputStream();
            header.write(first);
            header.write(second);
            long length = second & 0x7F;
            int extraBytes = length == 126 ? 2 : length == 127 ? 8 : 0;
            if (extraBytes > 0) {
                length = 0;
                for (int i = 0; i < extraBytes; i++) {
                    int b = fromOnos.readUnsignedByte();
                    header.write(b);
                    length = (length << 8) | b;
                }
            }
            synchronized (lock) {
                toClient.write(header.toByteArray());
                while (length > 0) {
                    int n = fromOnos.read(buffer, 0, (int) Math.min(buffer.length, length));
                    if (n < 0) {
                        throw new EOFException();
                    }
                    toClient.write(buffer, 0, n);
                    length -= n;
                }
                toClient.flush();
            }
        }
    }

    static String readHeader(InputStream in) throws IOException {
        ByteArrayOutputStream read = new ByteArrayOutputStream();
        int matched = 0;
        while (matched < 4) {
            int b = in.read();
            if (b < 0 || read.size() > 65536) {
                throw new EOFException();
            }
            read.write(b);
            matched = b == "\r\n\r\n".charAt(matched) ? matched + 1 : b == '\r' ? 1 : 0;
        }
        return read.toString(StandardCharsets.ISO_8859_1);
    }

    static void copy(InputStream in, OutputStream out) throws IOException {
        byte[] buffer = new byte[8192];
        int n;
        while ((n = in.read(buffer)) >= 0) {
            out.write(buffer, 0, n);
            out.flush();
        }
    }

    static void startThread(Runnable task) {
        Thread t = new Thread(task);
        t.setDaemon(true);
        t.start();
    }

    static void close(Socket s) {
        try {
            s.close();
        } catch (IOException ignored) {
            // Already closed.
        }
    }
}
