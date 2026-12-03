# Lab 1 : sans contrôleur

## But

Voir qu'un switch SDN ne fait que suivre des règles. Ici, **c'est vous qui décidez**, à la main.

## Temps

30 minutes

## Avant de commencer

La [topologie](../../01-topology/README.md) est construite et tout est démarré. ONOS est allumé, mais le switch n'y est pas encore connecté.

## Étapes

### 1. Le switch classique

Sur PC1 :

```
ping 10.0.0.2
ping 10.0.0.3
```

**Les deux pings passent.** Regardez les règles, sur le switch :

```bash
ovs-ofctl dump-flows br0
```

Il y a une seule règle : `actions=NORMAL`. Elle veut dire : « fais comme un switch classique ».

### 2. Enlever le cerveau du switch

Sur le switch :

```bash
ovs-vsctl set-fail-mode br0 secure
ovs-ofctl del-flows br0
ovs-ofctl dump-flows br0
```

La première commande interdit au switch de décider seul. La deuxième efface ses règles.

Sur PC1 :

```
ping 10.0.0.2
```

**Le ping échoue.** Le switch n'a plus de règle : il jette tout.

### 3. Écrire les règles

Sur le switch :

```bash
ovs-ofctl add-flow br0 in_port=1,actions=output:2
ovs-ofctl add-flow br0 in_port=2,actions=output:1
ovs-ofctl dump-flows br0
```

- Règle 1 : ce qui entre par le port 1 (PC1) sort par le port 2 (PC2).
- Règle 2 : ce qui entre par le port 2 (PC2) sort par le port 1 (PC1).

Sur PC1 :

```
ping 10.0.0.2
```

**Le ping passe.**

### 4. Et PC3 ?

Sur PC1 :

```
ping 10.0.0.3
```

**Le ping échoue** : aucune règle ne parle du port 3.

## Résultat attendu

| Étape | PC1 → PC2 | PC1 → PC3 |
|---|---|---|
| 1. Switch classique | Passe | Passe |
| 2. Sans règle | Échoue | Échoue |
| 3 et 4. Avec deux règles | Passe | Échoue |

## Questions

1. Pourquoi faut-il **deux** règles pour un seul ping ?
2. Refaites `dump-flows` après un ping. Que montre `n_packets` ?
3. Ajoutez une troisième règle : `in_port=3,actions=output:1`. Le ping PC1 → PC3 passe-t-il ? Pourquoi ?
4. Avec 50 PC, est-ce raisonnable d'écrire les règles à la main ?

## Si ça ne marche pas

| Problème | Solution |
|---|---|
| Le ping de l'étape 1 échoue | Vérifiez les adresses avec `show ip` sur les PC, et les câbles |
| Le ping de l'étape 2 passe encore | Refaites les deux premières commandes de l'étape 2 |
| Le ping de l'étape 3 échoue | PC1 doit être sur `eth0` et PC2 sur `eth1` |

**Suite :** [Lab 2 : avec ONOS](../lab2-with-onos/README.md)
