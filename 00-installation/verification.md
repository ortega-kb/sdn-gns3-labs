# Vérification : suis-je prêt ?

On vérifie seulement que les deux appareils s'allument. **Pas de câble ni d'adresse IP :** on fera cela ensemble pendant la séance.

Ouvrez votre projet `sdn-test`. S'il n'existe pas, créez-le.

## 1. Allumer ONOS

1. Si ONOS n'est pas déjà dans le projet, glissez **ONOS Controller** dedans.
2. Clic droit sur ONOS, puis **Start**.
3. Attendez **une minute**.
4. Double-cliquez dessus : la page de connexion s'ouvre.
5. Connectez-vous avec `onos` / `rocks`.

## 2. Allumer Open vSwitch

1. Si le switch n'est pas déjà dans le projet, glissez **Open vSwitch** dedans.
2. Clic droit sur le switch, puis **Start**.
3. Double-cliquez dessus : un terminal s'ouvre.
4. Tapez `ovs-vsctl show` : vous devez voir `Bridge br0`.

## 3. Cocher la liste

- [ ] ONOS s'allume.
- [ ] La page d'ONOS s'ouvre et je peux me connecter.
- [ ] Open vSwitch s'allume.
- [ ] `ovs-vsctl show` affiche `Bridge br0`.

**Tout est coché ? Vous êtes prêt.** Vous pouvez éteindre les appareils.

Il manque une case ? Regardez le [dépannage](../troubleshooting.md). Si le problème reste, **prévenez l'enseignant**.
