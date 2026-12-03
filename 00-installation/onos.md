# Ajouter le contrôleur ONOS dans GNS3

ONOS est le contrôleur SDN. Pour ce cours, on utilise une version préparée, et non celle proposée par GNS3.

## 1. Télécharger le fichier

Récupérez [onos-sdn.gns3a](../appliances/onos-sdn.gns3a) sur votre PC. Sur GitHub, utilisez le bouton **Download raw file**.

Ce petit fichier dit à GNS3 où trouver ONOS et comment le régler.

## 2. L'importer

1. Dans GNS3, ouvrez *File → Import appliance*.
2. Choisissez `onos-sdn.gns3a`.
3. Choisissez où l'installer :
   - **Linux :** Install the appliance on your local computer
   - **Windows :** Install the appliance on the GNS3 VM (recommended)
4. Allez jusqu'au bout de l'assistant.

## 3. Le démarrer

1. Ouvrez votre projet `sdn-test`.
2. Glissez **ONOS Controller** (dans *End devices*) dans le projet.
3. La première fois, GNS3 télécharge environ 600 Mo. **Attendez la fin.**
4. Démarrez-le et attendez **une minute**.

Pas besoin de câble ni d'adresse IP pour cet essai.

## 4. Ouvrir l'interface

1. Double-cliquez sur ONOS : une page s'ouvre dans votre navigateur.
2. Connectez-vous :

| Champ | Valeur |
|---|---|
| User | `onos` |
| Password | `rocks` |

Vous devez voir **No Devices Are Connected**. C'est normal : aucun switch n'est encore relié.

> Le numéro dans l'adresse (par exemple `5000`) est choisi par GNS3. Le vôtre peut être différent.

> Gardez **un seul onglet** ONOS ouvert. GNS3 n'accepte que quelques connexions à la fois.

## 5. Ouvrir Swagger

Swagger est la page qui permet d'envoyer des ordres à ONOS.

1. Dans la barre d'adresse, gardez le début et le numéro de port.
2. Remplacez la suite par `/onos/v1/docs/`. Par exemple :

```
http://localhost:5000/onos/v1/docs/
```

3. Si on vous demande un mot de passe, utilisez encore `onos` / `rocks`.

**Suite :** [vérifier que tout est prêt](verification.md)
