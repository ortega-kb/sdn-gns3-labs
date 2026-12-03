# Lab 3 : bloquer un flux

## But

Donner un ordre au contrôleur : **« bloque PC1 → PC3 »**. On ne touche pas au switch. On passe par l'API d'ONOS, avec Swagger.

## Temps

30 minutes

## Avant de commencer

Vous avez fini le [lab 2](../lab2-with-onos/README.md). Le switch est connecté à ONOS et `fwd` est active.

## Étapes

### 1. Vérifier que tout passe

Sur PC1 :

```
ping 10.0.0.2
ping 10.0.0.3
```

**Les deux pings passent.**

### 2. Ouvrir Swagger

1. Regardez l'adresse de la page d'ONOS, par exemple `http://localhost:5000/onos/ui`.
2. Ouvrez un nouvel onglet avec **le même début et le même port**, suivi de `/onos/v1/docs/` :

```
http://localhost:5000/onos/v1/docs/
```

3. Si un mot de passe est demandé : `onos` / `rocks`.

### 3. Envoyer la règle

1. Cliquez sur **flows**.
2. Cliquez sur **POST /flows/{deviceId}**.
3. Remplissez les champs :

| Champ | Valeur |
|---|---|
| deviceId | `of:0000000000000001` |
| appId | `org.onosproject.rest` |
| stream | le texte ci-dessous |

```json
{
  "priority": 50000,
  "timeout": 0,
  "isPermanent": true,
  "deviceId": "of:0000000000000001",
  "treatment": {},
  "selector": {
    "criteria": [
      { "type": "ETH_TYPE", "ethType": "0x0800" },
      { "type": "IPV4_SRC", "ip": "10.0.0.1/32" },
      { "type": "IPV4_DST", "ip": "10.0.0.3/32" }
    ]
  }
}
```

Ce texte est aussi dans le fichier [block-h1-h3.json](block-h1-h3.json).

4. Cliquez sur **Try it out!**

Le code de réponse doit être **201** : la règle est créée.

5. Dans la réponse, repérez `location`. **Notez le grand nombre à la fin** : c'est le numéro de votre règle.

| Partie de la règle | Ce qu'elle dit |
|---|---|
| `selector` | Quels paquets ? Ceux de 10.0.0.1 vers 10.0.0.3 |
| `treatment` | Que faire ? Rien : le paquet est jeté |
| `priority` | 50000, donc avant les règles de `fwd` (10) |

### 4. Tester

Sur PC1 :

```
ping 10.0.0.3
ping 10.0.0.2
```

**PC1 → PC3 échoue, PC1 → PC2 passe.**

### 5. Retrouver la règle

Sur le switch :

```bash
ovs-ofctl -O OpenFlow13 dump-flows br0
```

Cherchez `priority=50000`. Refaites le ping vers PC3, puis la commande : `n_packets` augmente.

### 6. Supprimer la règle

Dans Swagger :

1. Cliquez sur **DELETE /flows/{deviceId}/{flowId}**.
2. Remplissez les champs :

| Champ | Valeur |
|---|---|
| deviceId | `of:0000000000000001` |
| flowId | le numéro noté à l'étape 3 |

3. Cliquez sur **Try it out!** Le code doit être **204**.

Attendez 5 secondes, puis sur PC1 :

```
ping 10.0.0.3
```

**Le ping passe de nouveau.**

## Résultat attendu

| Étape | PC1 → PC2 | PC1 → PC3 |
|---|---|---|
| 1. Avant | Passe | Passe |
| 4. Règle envoyée | Passe | Échoue |
| 6. Règle supprimée | Passe | Passe |

## Questions

1. Avez-vous tapé une commande de configuration sur le switch ?
2. Que se passerait-il avec une priorité de 5 au lieu de 50000 ?
3. La règle bloque PC1 → PC3. Le ping PC3 → PC1 passe-t-il ? Pourquoi ?
4. Écrivez une règle qui bloque PC2 → PC3, et testez-la.

## Si ça ne marche pas

| Problème | Solution |
|---|---|
| Swagger ne s'ouvre pas | Vérifiez le port : c'est celui de la page d'ONOS |
| Code 400 | Le texte est mal copié. Recopiez-le en entier, accolades comprises |
| Code 404 | Vérifiez `deviceId` et `flowId` |
| Code 201, mais le ping passe encore | Attendez 5 secondes. Vérifiez les adresses dans la règle |
