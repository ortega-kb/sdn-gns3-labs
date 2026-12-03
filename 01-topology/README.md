# Construire la topologie

Cette topologie sert aux trois labs. Gardez le même projet du début à la fin.

## 1. Le schéma

![Topologie : ONOS relié à eth15 du switch, PC1 à eth0, PC2 à eth1 et PC3 à eth2](topology.drawio.png)

- **Trait orange pointillé :** les ordres d'ONOS au switch.
- **Traits bleus :** le trafic des PC.

Il y a deux réseaux :

| Réseau | Qui ? | Adresses |
|---|---|---|
| Les PC (données) | PC1, PC2, PC3 | 10.0.0.1, 10.0.0.2, 10.0.0.3 (/24) |
| Le contrôle | Switch et ONOS | 192.168.100.1 et 192.168.100.10 (/24) |

## 2. Câbler

1. Créez un nouveau projet.
2. Ajoutez **3 VPCS**, **1 Open vSwitch** et **1 ONOS Controller**.
3. Branchez les câbles :

| De | Vers le switch |
|---|---|
| PC1, e0 | **eth0** |
| PC2, e0 | **eth1** |
| PC3, e0 | **eth2** |
| ONOS, eth0 | **eth15** |

> Respectez bien les ports. Pour OpenFlow, `eth0` est le **port 1**, `eth1` le **port 2** et `eth2` le **port 3**.

**Ne démarrez rien encore.**

## 3. Donner les adresses de contrôle

**ONOS :** clic droit, puis **Edit config**. Effacez tout, collez ceci et enregistrez :

```
auto eth0
iface eth0 inet static
    address 192.168.100.10
    netmask 255.255.255.0
```

**Open vSwitch :** faites pareil avec :

```
auto eth15
iface eth15 inet static
    address 192.168.100.1
    netmask 255.255.255.0
```

Démarrez maintenant tous les appareils.

## 4. Donner les adresses des PC

Sur PC1 :

```
ip 10.0.0.1/24
save
```

Sur PC2 :

```
ip 10.0.0.2/24
save
```

Sur PC3 :

```
ip 10.0.0.3/24
save
```

## 5. Préparer le switch

Double-cliquez sur le switch et tapez :

```bash
ovs-vsctl del-port br0 eth15
ovs-vsctl set bridge br0 other-config:datapath-id=0000000000000001
ovs-vsctl set bridge br0 protocols=OpenFlow10,OpenFlow13
```

| Ligne | À quoi elle sert |
|---|---|
| 1 | Sépare le port d'ONOS de ceux des PC |
| 2 | Donne au switch un identifiant, le même pour tous les étudiants |
| 3 | Choisit des versions d'OpenFlow qui marchent avec ONOS |

Vous ne le faites qu'une fois : ces réglages sont enregistrés.

## 6. Vérifier

Sur le switch :

```bash
ping -c 3 192.168.100.10
```

Vous devez voir des réponses d'ONOS.

**Suite :** [Lab 1 : sans contrôleur](../labs/lab1-without-controller/README.md)
