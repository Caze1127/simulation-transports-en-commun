# Partie 5 — Héritage et factorisation

## 1. Nouvelle architecture

### 1.1 Une seule classe avec un code de caractère

Une variable `int` et des `if/switch` pour les caractères 0 (standard), 1 (stressé), 2 (lunatique) centralisent les comportements dans une classe, mais **obligent à modifier cette classe à chaque nouveau caractère**. Le code devient difficile à maintenir : cette solution ne satisfait pas le principe ouvert/fermé et multiplie les branchements.

### 1.2 Une classe par caractère implémentant Passager et Usager

Le client utilise le polymorphisme, mais recopier toute la classe `PassagerStandard` dans les deux autres provoque une **forte duplication** : constructeur, état, accesseurs, modificateurs, `toString`, gestion des erreurs et sortie à destination. Chaque correction doit être répliquée.

### 1.3 Héritage et classe de base

Hériter directement de `PassagerStandard` permet de réutiliser son code, mais cela fait d'un caractère particulier la classe de base et rend confuse la séparation entre règles communes et règles variables. La sortie à destination, les contrôles d'erreurs et le code d'accès au bus restent communs. Une classe `PassagerAbstrait` factorise les éléments partagés. `PassagerStandard`, `PassagerStresse` et `PassagerLunatique` en héritent. Voir `docs/architecture-partie5.png`.

## 2. Réalisation

### 2.1 PassagerAbstrait

- `PassagerAbstrait` implémente les interfaces `Usager` et `Passager` ; chaque sous-classe en hérite.
- La classe contient les champs privés `nom`, `destination`, `etat` et les méthodes communes de gestion de l'état.
- La destination est accessible aux classes filles par l'accesseur `protected final int destination()`, plutôt que par un champ `protected`, pour préserver l'encapsulation. `protected` rend l'accesseur accessible aux sous-classes.
- Le constructeur de chaque sous-classe appelle `super(nom, destination)` afin d'initialiser l'état commun. Sans `super(...)`, Java insère un appel implicite à `super()` ; or `PassagerAbstrait` n'a pas de constructeur sans argument, donc la compilation échoue.

### 2.2 Paramétrer les comportements

Les anciennes méthodes `monterDans()` et `nouvelArret()` contenaient du code commun : contrôles, conversion d'exceptions, gestion du transport et sortie à destination. Le recopier dans chaque sous-classe poserait encore un problème de duplication.

Le patron de méthode (**Template Method**) fixe ces étapes dans `PassagerAbstrait` et délègue seulement les variantes à deux méthodes abstraites :

```java
protected abstract void choixPlaceMontee(Bus bus);
protected abstract void choixChangerPlace(Bus bus, int arret);
```

Elles sont abstraites parce que **chaque caractère doit définir son propre comportement**. Elles sont `protected` pour être redéfinies par les classes filles, sans exposition dans l'interface publique du client. Elles ne doivent pas être `private`, ce qui empêcherait la redéfinition.

**Caractère standard :** à la montée, demande assis, sinon debout ; au dernier arrêt avant sa destination, demande à passer debout s'il est assis et si une place debout est disponible.

**Caractère stressé :** à la montée, demande uniquement une place assise ; dès le troisième arrêt avant sa destination (ou plus tard), il demande à passer debout s'il est encore assis et si une place est disponible.

**Caractère lunatique :** à la montée, demande uniquement une place debout ; à chaque arrêt avant destination, demande à inverser sa position si la place correspondante est disponible.

La sortie à destination est gérée **une seule fois** dans le patron commun, avant l'appel au comportement variable. Une demande refusée faute de place conserve l'état existant.

Les accesseurs, modificateurs et patrons communs sont déclarés `final` pour préserver les invariants et les règles partagées ; les classes concrètes sont `final` pour empêcher des héritages non prévus de ces caractères particuliers.

### 2.3 Factoriser les tests

`PassagerAbstraitTest` rassemble les tests communs d'instanciation, d'état, de sortie à destination et d'exceptions. Elle déclare une méthode abstraite de fabrication :

```java
protected abstract PassagerAbstrait creerPassager(String nom, int destination);
```

La méthode retourne `PassagerAbstrait` et non `Passager`/`Usager` car ces interfaces n'exposent pas ensemble les accesseurs, les modificateurs et les autres opérations nécessaires aux tests communs. Le type abstrait donne accès au comportement commun à vérifier.

Les classes `PassagerStandardTest`, `PassagerStresseTest` et `PassagerLunatiqueTest` héritent de cette classe de tests et redéfinissent `creerPassager` pour fabriquer leur propre objet. Chaque classe contient aussi ses tests spécifiques (préférence de place, changement de place et cas de refus).

Le nombre de tests de `PassagerStandardTest` ne devrait pas diminuer lors de l'extraction : **les méthodes annotées `@Test` sont héritées** dans JUnit 5. La factorisation change l'emplacement du code, pas la couverture fonctionnelle des tests correspondants.

## Vérification

- Compilation des sources principales et des tests avec `javac` : réussie.
- Simulation locale des assertions et de la découverte des tests (outil de vérification, pas le moteur JUnit officiel) : **75 tests exécutés, 75 réussis**.
- `Simple.java` : compilation et exécution réussies ; son affichage reste conforme à l'exemple fourni pour cette configuration.
- Tests Maven/JUnit 5 officiels : non exécutés ici (Maven et les dépendances JUnit ne sont pas disponibles localement).

## Conclusion

La version obtenue suit le principe **ouvert à l'extension, fermé à la modification** pour les nouveaux caractères. Le cadre commun reste dans `PassagerAbstrait`, les comportements variables dans les sous-classes et les tests partagés dans `PassagerAbstraitTest`.
