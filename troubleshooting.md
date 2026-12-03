# Dépannage

Cherchez votre problème dans la bonne partie :

1. [Installation sous Linux](#1-installation-sous-linux)
2. [Installation sous Windows](#2-installation-sous-windows)
3. [ONOS](#3-onos)
4. [Le switch](#4-le-switch)
5. [Les PC et les pings](#5-les-pc-et-les-pings)
6. [Repartir de zéro](#6-repartir-de-zéro)
7. [Demander de l'aide](#7-demander-de-laide)

## 1. Installation sous Linux

| Problème | Solution |
|---|---|
| `permission denied` avec Docker | Tapez `sudo usermod -aG ubridge,wireshark,docker $USER`, puis **redémarrez le PC** |
| `Cannot connect to the Docker daemon` | Tapez `sudo systemctl enable --now docker` |
| Erreur `uBridge` au démarrage d'un appareil | Même solution que la première ligne |
| Le téléchargement de l'image s'arrête | Vérifiez Internet, puis glissez de nouveau l'appareil dans le projet |

## 2. Installation sous Windows

| Problème | Solution |
|---|---|
| `GNS3 VM` n'est pas en vert | Ouvrez *Help → Setup Wizard* et refaites l'étape 4 du [guide Windows](00-installation/windows.md) |
| Message sur des versions différentes | GNS3 et la GNS3 VM doivent avoir **la même version** |
| Message sur la virtualisation ou KVM | Activez la virtualisation (VT-x ou AMD-V) dans le BIOS/UEFI |
| La GNS3 VM manque de mémoire | Mettez **4096 MB** dans le Setup Wizard |
| L'appareil demande Docker sur Windows | Supprimez-le et réimportez-le en choisissant **GNS3 VM** |

## 3. ONOS

| Problème | Solution |
|---|---|
| La page ne s'ouvre pas | Vérifiez qu'ONOS est démarré, attendez **une minute**, puis rechargez la page |
| `invalid authentication token` | Voir [Mauvaise version d'ONOS](#mauvaise-version-donos) |
| Swagger s'ouvre, mais la liste est vide | Voir [Mauvaise version d'ONOS](#mauvaise-version-donos) |
| La page reste bloquée | Fermez les autres onglets ONOS. Si ça ne suffit pas, arrêtez ONOS et redémarrez-le |
| Le mot de passe est refusé | Utilisateur `onos`, mot de passe `rocks`, en minuscules |
| Le port n'est pas 5000 | C'est normal : GNS3 choisit le numéro |

### Mauvaise version d'ONOS

Vous avez sûrement une autre version que celle du cours.

1. Arrêtez ONOS et supprimez-le du projet.
2. Supprimez son modèle de la liste des appareils.
3. Téléchargez de nouveau [onos-sdn.gns3a](appliances/onos-sdn.gns3a).
4. Importez-le en suivant le [guide ONOS](00-installation/onos.md).

## 4. Le switch

| Problème | Solution |
|---|---|
| `eth0` n'est pas dans `br0` | Vous avez pris **Open vSwitch management**. Prenez **Open vSwitch** |
| Le ping vers 192.168.100.10 échoue | Voir [Le switch ne joint pas ONOS](#le-switch-ne-joint-pas-onos) |
| Pas de `is_connected: true` | Voir [Le switch ne se connecte pas](#le-switch-ne-se-connecte-pas) |
| Mes règles ont disparu | C'est normal après un redémarrage. Les réglages restent, mais il faut réécrire les règles |

### Le switch ne joint pas ONOS

1. Vérifiez le câble : **eth15** du switch vers **eth0** d'ONOS.
2. Sur le switch, tapez :

```bash
ip addr show eth15
```

3. Vous devez voir `192.168.100.1`. Sinon, refaites l'étape 3 de la [topologie](01-topology/README.md), puis redémarrez le switch.
4. Vérifiez qu'ONOS a bien l'adresse `192.168.100.10` dans **Edit config**.

### Le switch ne se connecte pas

Le ping vers ONOS passe, mais `is_connected: true` n'apparaît pas :

```bash
ovs-vsctl set bridge br0 protocols=OpenFlow10,OpenFlow13
ovs-vsctl set-controller br0 tcp:192.168.100.10:6653
```

Attendez 15 secondes, puis tapez `ovs-vsctl show`.

## 5. Les PC et les pings

| Problème | Solution |
|---|---|
| Le PC n'a plus d'adresse | Remettez-la (`ip 10.0.0.1/24` sur PC1), puis tapez `save` |
| Lab 1 : le ping échoue dès le début | Le switch a peut-être gardé les réglages d'un essai. Voir [Repartir de zéro](#6-repartir-de-zéro) |
| Lab 1 : le ping échoue avec les deux règles | PC1 doit être sur `eth0` et PC2 sur `eth1` |
| Lab 2 : le ping échoue avec `fwd` | Attendez 10 secondes. Vérifiez `is_connected: true` et que `fwd` est active |
| Lab 2 : un PC manque dans ONOS | Faites un ping depuis ce PC : ONOS le découvre quand il parle |
| Lab 3 : PC1 → PC3 passe encore | Attendez 5 secondes, puis vérifiez les adresses dans la règle |
| Lab 3 : PC1 → PC3 reste bloqué à la fin | La règle existe encore : refaites le **DELETE** dans Swagger |

## 6. Repartir de zéro

Ces commandes remettent le switch comme **au début du lab 1** :

```bash
ovs-vsctl del-controller br0
ovs-vsctl set-fail-mode br0 standalone
ovs-ofctl del-flows br0
ovs-ofctl add-flow br0 priority=0,actions=NORMAL
```

Dans ONOS, arrêtez aussi **Reactive Forwarding** : menu **☰**, **Applications**, puis le carré **■**.

## 7. Demander de l'aide

Envoyez à l'enseignant :

1. votre système (Linux ou Windows) et votre version de GNS3 ;
2. le lab et le numéro de l'étape ;
3. une capture d'écran du message ;
4. ce qu'affiche `ovs-vsctl show` sur le switch, si le problème vient du réseau.
