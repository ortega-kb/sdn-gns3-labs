# Préparer GNS3 sous Linux

Sous Linux, le switch et le contrôleur tournent dans Docker, directement sur votre PC.

## 1. Installer GNS3

Vous l'avez déjà ? Passez à l'étape 2.

**Ubuntu ou Linux Mint :**

```bash
sudo add-apt-repository ppa:gns3/ppa
sudo apt update
sudo apt install gns3-gui gns3-server
```

Répondez **Yes** aux deux questions sur Wireshark et uBridge.

**Autre distribution :** suivez la [documentation de GNS3](https://docs.gns3.com/docs/getting-started/installation/linux).

## 2. Installer Docker

Vous l'avez déjà ? Passez à l'étape 3.

**Ubuntu ou Linux Mint :**

```bash
sudo apt install docker.io
```

**Autre distribution :** suivez la [documentation de Docker](https://docs.docker.com/engine/install/).

## 3. Donner les droits à votre compte

```bash
sudo usermod -aG ubridge,wireshark,docker $USER
```

**Redémarrez ensuite l'ordinateur.** Sinon, les droits ne sont pas pris en compte.

## 4. Vérifier Docker

```bash
docker run --rm hello-world
```

Vous devez lire `Hello from Docker!`, sans utiliser `sudo`.

## 5. Régler GNS3

1. Ouvrez GNS3.
2. Si l'assistant **Setup Wizard** s'ouvre, choisissez **Run appliances on my local computer**.
3. Gardez les autres réglages proposés.

**Suite :** [ajouter le switch](openvswitch.md)
