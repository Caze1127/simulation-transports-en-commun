# Partie 3 – Première réalisation du paquetage `tec`

## 1. Deuxième itération : instanciation et changement d’état

### 1.1.1. Combien de cas d’instanciation ?

**PassagerStandard : un seul cas d’instanciation.** Le constructeur crée toujours un passager **dehors**. Les états assis et debout sont obtenus ensuite par les modificateurs `accepterPlaceAssise()` et `accepterPlaceDebout()`.

**Autobus : quatre cas de disponibilité**, selon que les capacités assises et debout sont nulles ou strictement positives : places dans les deux catégories, uniquement assises, uniquement debout, aucune place. Les capacités et les compteurs sont représentés par deux `JaugeNaturel`.

### 1.1.2. Changement d’état

Les tests créent un nouvel objet, appellent un modificateur et vérifient son état avec les accesseurs et les assertions JUnit.

- Pour `PassagerStandard` : `accepterPlaceAssise()`, `accepterPlaceDebout()`, `accepterSortie()`.
- Pour `Autobus` : `demanderPlaceAssise()`, `demanderPlaceDebout()`, `demanderChangerEnAssis()`, `demanderChangerEnDebout()`.

Dans cette itération seulement, les interactions sont supposées absentes et les appels peuvent utiliser `null` comme substitut. Dans le code final joint, les interactions sont implémentées pour répondre également à la troisième itération.

### 1.2. Fin de l’itération

Le sujet précise que `Simple.java` doit compiler mais que son résultat reste incorrect à ce stade. Le projet livré fournit aussi l’implémentation complète de la troisième itération et produit le résultat correct.

## 2. Troisième itération : interactions et stockage des passagers

### 2.1. Classes faussaires

**Condition de substitution de `FauxPassager` à `PassagerStandard` :** il faut que `FauxPassager` implémente le type abstrait `Passager` attendu par les méthodes de `Autobus`. L’implémentation du faux ne doit reproduire que les comportements nécessaires aux tests.

**Condition de substitution des `FauxBus*` à `Autobus` :** ces classes doivent implémenter `Bus` pour `nouvelArret(Bus, ...)`, et `Transport` pour être passées à `monterDans(Transport)`.

Les cinq classes de départ sont copiées et adaptées pour implémenter les interfaces : **leur logique d’enregistrement des appels dans `message` est conservée**.

### 2.2. Ordre des tests

**Comment passer l’objet receveur en paramètre ?** Avec le mot-clé `this` : `bus.demanderPlaceAssise(this)` transmet au bus la référence du passager courant.

**Comment comparer deux chaînes Java ?** Avec la méthode `equals()` ou l’assertion JUnit `assertEquals(attendu, obtenu)` ; il ne faut pas utiliser `==` pour comparer leur contenu.

Les tests `FaussairesPassagerStandardTest` vérifient les demandes lors de la montée et de l’arrivée à destination. Les tests `FaussairesAutobusTest` vérifient la trace des acceptations et des notifications d’arrêt. Pour le stockage, `Autobus` dispose d’un tableau `Passager[]`, conformément à la consigne de l’énoncé.

### 2.3. Test d’intégration

`Simple.java` doit afficher les états suivants :

```text
[arret:1, assis:0, debout:0]
[arret:2, assis:1, debout:1]
Kaylee assis
Jayne debout
[arret:3, assis:1, debout:2]
Kaylee assis
Jayne debout
Inara debout
[arret:4, assis:1, debout:1]
Kaylee assis
Jayne dehors
Inara debout
[arret:5, assis:0, debout:0]
Kaylee dehors
Jayne dehors
Inara dehors
```

## 3. Nouvelle architecture

Le diagramme `docs/architecture-partie3.svg` présente les interfaces et les classes concrètes, les classes faussaires et les associations. Le client dépend des interfaces publiques `Usager` et `Transport`. Les communications internes passent par `Passager` et `Bus`.

## 2.4. Bonus Mockito

Le bonus Mockito n’est pas inclus : les tests utilisent les objets faussaires fournis, conformément à la partie obligatoire.
