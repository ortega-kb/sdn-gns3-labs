# Lab 2 : avec ONOS

## But

Confier la décision au contrôleur. Ici, **c'est ONOS qui écrit les règles**.

## Temps

45 minutes

## Avant de commencer

Vous avez fini le [lab 1](../lab1-without-controller/README.md), et tout est encore allumé.

## Étapes

### 1. Connecter le switch à ONOS

Sur le switch :

```bash
ovs-ofctl del-flows br0
ovs-vsctl set-controller br0 tcp:192.168.100.10:6653
```

Attendez 15 secondes, puis tapez :

```bash
ovs-vsctl show
```

Vous devez voir `is_connected: true`.

Double-cliquez sur ONOS et connectez-vous (`onos` / `rocks`). **Le switch apparaît dans le schéma**, et *ONOS Summary* affiche `Devices 1`.

### 2. Tester le ping

Sur PC1 :

```
ping 10.0.0.2
```

**Le ping échoue.** ONOS connaît le switch, mais personne ne lui a demandé de faire passer le trafic.

### 3. Activer Reactive Forwarding

Dans ONOS :

1. Ouvrez le menu **☰**, en haut à gauche, puis **Applications**.
2. Dans **Search**, tapez `fwd`.
3. Cliquez sur la ligne **Reactive Forwarding**.
4. Cliquez sur le triangle **▶**, en haut à droite.
5. Confirmez avec **OK**.

Refaites les pings. Sur PC1 :

```
ping 10.0.0.2
ping 10.0.0.3
```

**Ils passent.** Vous n'avez écrit aucune règle.

### 4. Regarder ce que fait ONOS

**Les PC :** menu **☰**, puis **Hosts**. Les trois PC apparaissent avec leurs adresses.

**Le schéma :** menu **☰**, puis **Topology**. *ONOS Summary* affiche `Hosts 3`. Pour dessiner les PC, fermez le menu, cliquez dans le schéma, puis appuyez sur la touche **H**.

**Les règles :** lancez un ping continu sur PC1 :

```
ping 10.0.0.2 -t
```

Pendant ce temps, sur le switch :

```bash
ovs-ofctl -O OpenFlow13 dump-flows br0
```

Repérez les règles `priority=10` : c'est `fwd` qui les a écrites. Arrêtez ensuite le ping avec **Ctrl+C**.

**Les messages OpenFlow :**

1. Dans GNS3, clic droit sur le câble entre le switch et ONOS, puis **Start capture**.
2. Dans Wireshark, tapez le filtre `openflow_v4`.
3. Attendez 20 secondes, puis refaites un ping de PC1 vers PC2.
4. Cherchez **PACKET_IN**, **FLOW_MOD** et **PACKET_OUT**.

### 5. Couper le lien avec ONOS

1. Sur PC1, lancez `ping 10.0.0.2 -t`.
2. Pendant le ping, clic droit sur le câble entre le switch et ONOS, puis **Suspend**.
3. Observez le ping : **il continue**.
4. Arrêtez le ping avec **Ctrl+C**.
5. Remettez le câble : clic droit, puis **Resume**.

## Résultat attendu

| Étape | Ping PC1 → PC2 |
|---|---|
| 2. ONOS sans `fwd` | Échoue |
| 3. ONOS avec `fwd` | Passe |
| 5. Lien coupé pendant le ping | Continue |

## Questions

1. Qui a écrit les règles `priority=10` ?
2. Dans Wireshark, quel message part du switch vers ONOS quand il ne sait pas quoi faire ?
3. Pourquoi le ping continue-t-il quand ONOS n'est plus joignable ?
4. Lien coupé, essayez un ping entre deux PC qui n'ont pas communiqué depuis plus d'une minute. Que se passe-t-il ? Pourquoi ?

## Si ça ne marche pas

| Problème | Solution |
|---|---|
| Pas de `is_connected: true` | Testez `ping 192.168.100.10` sur le switch. Refaites l'étape 5 de la topologie |
| Le ping échoue avec `fwd` | Attendez 10 secondes. Vérifiez que la ligne `fwd` a une coche verte |
| Un PC manque dans **Hosts** | Faites un ping depuis ce PC : ONOS le découvre quand il parle |
| Le ping passe déjà à l'étape 2 | `fwd` est restée active d'un essai précédent. Arrêtez-la avec le carré **■** |

**Suite :** [Lab 3 : bloquer un flux](../lab3-block-a-flow/README.md)
