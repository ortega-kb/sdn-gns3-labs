# Préparer GNS3 sous Windows

Sous Windows, le switch et le contrôleur tournent dans la **GNS3 VM**. C'est une machine virtuelle Linux qui contient déjà Docker.

**N'installez pas Docker Desktop :** il n'est pas nécessaire.

## Avant de commencer

| Il vous faut | Conseil |
|---|---|
| Mémoire du PC | 8 Go ou plus |
| Virtualisation | Activée dans le BIOS/UEFI |
| VMware Workstation | Conseillé par GNS3 |

VirtualBox est possible aussi, mais GNS3 conseille VMware.

## 1. Installer GNS3

Vous l'avez déjà ? Passez à l'étape 2.

1. Téléchargez GNS3 sur [gns3.com](https://www.gns3.com/software/download).
2. Lancez le programme et gardez les choix proposés.

## 2. Télécharger la GNS3 VM

1. Dans GNS3, ouvrez *Help → About* et notez votre version.
2. Téléchargez la GNS3 VM sur [gns3.com](https://www.gns3.com/software/download-vm).
3. Prenez **la même version que GNS3**, pour votre logiciel (VMware Workstation ou VirtualBox).
4. Décompressez le fichier `.zip`. Vous obtenez `GNS3 VM.ova`.

Si la version proposée est différente, cherchez la vôtre sur la [page des versions de GNS3](https://github.com/GNS3/gns3-gui/releases).

## 3. Importer la GNS3 VM

Dans VMware Workstation :

1. Cliquez sur **Open a Virtual Machine**.
2. Choisissez `GNS3 VM.ova`.
3. Gardez le nom `GNS3 VM` et cliquez sur **Import**.
4. Ne la démarrez pas : GNS3 le fera.

## 4. Relier GNS3 à la GNS3 VM

1. Dans GNS3, ouvrez *Help → Setup Wizard*.
2. Choisissez **Run appliances in a virtual machine**.
3. Gardez les réglages du serveur local et cliquez sur **Next**.
4. Choisissez **VMware (recommended)**, puis `GNS3 VM`. Si elle n'apparaît pas, cliquez sur **Refresh**.
5. Mettez **RAM size** à **4096 MB**, car ONOS a besoin de mémoire.
6. Terminez l'assistant. La GNS3 VM démarre.

## 5. Vérifier

Dans GNS3, regardez le panneau **Servers Summary** : `GNS3 VM` doit être en **vert**.

**Suite :** [ajouter le switch](openvswitch.md)
