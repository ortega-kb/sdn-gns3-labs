# Ajouter le switch Open vSwitch dans GNS3

## 1. Ajouter l'appliance

1. Dans GNS3, ouvrez *File → New template*.
2. Choisissez **Install an appliance from the GNS3 server (recommended)**.
3. Dans **Filter**, tapez `Open vSwitch`.
4. Choisissez **Open vSwitch**, puis cliquez sur **Install**.
5. Choisissez où l'installer :
   - **Linux :** Install the appliance on your local computer
   - **Windows :** Install the appliance on the GNS3 VM (recommended)
6. Allez jusqu'au bout de l'assistant.

> **Attention :** ne prenez pas **Open vSwitch management**. Les ports n'y sont pas réglés de la même façon, et les labs ne correspondraient plus.

## 2. L'essayer

1. Créez un projet nommé `sdn-test`.
2. Glissez **Open vSwitch** dans le projet. La première fois, GNS3 télécharge l'image.
3. Démarrez-le et double-cliquez dessus.
4. Tapez :

```bash
ovs-vsctl show
```

Vous devez voir `Bridge br0` et une liste de ports (`eth0`, `eth1`…).

**Suite :** [ajouter le contrôleur](onos.md)
