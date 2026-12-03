#!/bin/bash
# Start the web relay (and restart it if it stops), then start ONOS.
(
  while true; do
    java -Xmx32m -cp /opt/relay Relay
    sleep 1
  done
) &
exec /root/onos/bin/onos-service server
