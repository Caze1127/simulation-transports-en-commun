# Partie 4 — Les exceptions et les tests

## 1. Première expérimentation — `JaugeNaturel`

### 1.1. Lever une exception

Les constructions `new JaugeNaturel(78, 13, 0)` et `new JaugeNaturel(-45, -45, -45)` sont invalides, car `vigieMin >= vigieMax`. Le constructeur lève donc `IllegalArgumentException` avant d'initialiser l'objet. Les deux anciens tests acceptant des seuils inversés ou égaux ont été remplacés par `testCreationNonValide`.

**Pourquoi une seule exception est-elle levée dans le code initial ?** La première exception interrompt immédiatement l'exécution du bloc courant. La seconde instruction de construction n'est jamais atteinte si on n'intercepte pas la première exception.

### 1.2. Capturer une exception

**Pourquoi deux blocs `try/catch` ?** Pour que la première exception n'empêche pas la vérification du deuxième cas invalide. Les assertions `assertThrows` de JUnit permettent aussi de tester chaque cas séparément.

**Quelle valeur ont `inverse` et `egale` dans `catch` ?** Avec une déclaration préalable `IJauge inverse = null`, puis une affectation dans le `try`, elles restent `null` lorsque le constructeur échoue avant l'affectation. Elles sont testées avec `assertNull`.

**Comment déclarer ces variables ?** Les déclarer avant le `try`, dans la portée englobante, en les initialisant à `null`. Une variable déclarée à l'intérieur du `try` n'est pas visible dans le `catch`.

### 1.3. Exception contrôlée

**Classe de base de `NullPointerException` :** `RuntimeException`, elle-même sous-classe de `Exception` et de `Throwable`.

**Résultat de `throw new NullPointerException("Attention")` :** la compilation fonctionne sans `throws`. Si l'exception n'est pas interceptée, le test échoue au moment de l'exécution.

**Pourquoi `ClassNotFoundException` est-elle contrôlée ?** Elle hérite de `Exception` sans hériter de `RuntimeException`. Le compilateur exige donc sa capture ou sa déclaration par `throws ClassNotFoundException`.

**Corriger les autres erreurs sans capturer :** propager l'exception dans les signatures des méthodes appelantes avec `throws ClassNotFoundException` (ou un type parent compatible). Pour un test JUnit, la méthode de test peut déclarer `throws ClassNotFoundException`.

**Résultat de l'exécution :** une exception contrôlée propagée sans être capturée fait échouer le test à l'exécution ; une méthode `assertThrows(ClassNotFoundException.class, ...)` vérifie au contraire qu'elle est attendue.

## 2. Quatrième itération — Gestion des erreurs

### 2.1. Indiquer et tester les erreurs

Le code rejette les seuils de jauge incohérents, les capacités négatives, les noms absents ou vides, les destinations nulles ou négatives, les montées répétées, les sorties d'un passager absent, les changements de place incompatibles, les transports incompatibles et les numéros d'arrêt dépassant la destination du passager. Le stockage d'un passager incohérent est également détecté au nouvel arrêt. Les capacités dont la somme dépasse la taille maximale d'un tableau sont refusées.

**Catégories d'exceptions :** les constructeurs et opérations internes au paquetage émettent `IllegalArgumentException` ou `IllegalStateException` (non contrôlées). Les méthodes publiques `monterDans(Transport)` et `allerArretSuivant()` interceptent les erreurs internes et les convertissent en `UsagerInvalideException` (contrôlée), en précisant autant que possible l'usager et le transport concernés.

Les tests de ces cas sont dans `ExceptionsEtConstructeursTest.java` ; les expérimentations pédagogiques sont dans `ExceptionsPedagogiquesTest.java`.

### 2.2. Masquage d'information

Les contrats destinés au client sont `public interface Usager` et `public interface Transport`. Les interfaces internes `Passager`, `Bus` et `IJauge`, ainsi que `EtatPassager` et `JaugeNaturel`, ont une visibilité limitée au paquetage (pas de `public`).

**Problème :** une méthode d'interface est implicitement `public`, même si l'interface elle-même est privée au paquetage. Une classe publique qui implémente simultanément l'interface publique et l'interface interne doit déclarer publiques les méthodes correspondantes. Les interfaces internes sont masquées pour le code client, mais les signatures des méthodes de classes concrètes publiques peuvent encore apparaître.

**Solution stricte proposée :** introduire une façade publique qui n'expose que les opérations de `Usager` ou `Transport`, et déléguer les opérations internes à des classes/adaptateurs de visibilité paquetage. **Inconvénient :** davantage de classes et de délégation, ainsi qu'un code plus complexe à maintenir.

**État de cette livraison :** les interfaces et classes auxiliaires ont bien une visibilité paquetage ; la solution de façade stricte est expliquée mais n'est **pas implémentée**, afin de conserver les contrats et tests de la partie 3 inchangés.

### 2.3. Deuxième constructeur

`Autobus(int nbPlace)` appelle `this(nbPlace, nbPlace)` ; par exemple `new Autobus(2)` invoque d'abord le constructeur à un paramètre, qui délègue au constructeur principal `Autobus(2, 2)`, lequel initialise les jauges et le tableau.

`PassagerStandard(int destination)` appelle `this("PassagerStandard" + destination, destination)` ; par exemple `new PassagerStandard(5)` délègue à `PassagerStandard("PassagerStandard5", 5)`, qui valide et initialise tous les attributs.

**Dans quels cas tester ?** Tester la construction normale, les propriétés initiales, les bornes invalides (capacités négatives et destination non positive), et l'équivalence entre les deux constructeurs.

### 2.4. Fin de l'itération

**Duplication de code persistante :** des opérations communes restent redéclarées ou relayées entre les interfaces internes et publiques (par exemple `nom()`), et la logique des états et des places se retrouve dans plusieurs classes. Une factorisation supplémentaire nécessiterait de restructurer le modèle.

**Duplication d'instance persistante :** à chaque changement d'état, `PassagerStandard` instancie un nouvel `EtatPassager` alors que les trois états possibles sont constants et pourraient être partagés. De plus, une même entité passager est référencée à la fois par le code client et par le tableau interne du bus ; il faut conserver leur identité et éviter des entrées répétées.

**Autres limites :** les modifications de plusieurs objets ne sont pas transactionnelles si une erreur apparaît au milieu ; la classe `Autobus` dépend de l'implémentation concrète de la jauge pour son stockage ; les méthodes des interfaces internes apparaissent encore dans les classes publiques ; le numéro d'arrêt est stocké seulement dans le bus.

## 3. Nouvelle architecture

Consulter `docs/architecture-partie4.png` ou `docs/architecture-partie4.svg`. Le diagramme inclut les interfaces publiques et internes, la nouvelle interface `IJauge`, les deux constructeurs de chaque classe, la composition avec `EtatPassager` et les jauges, le tableau de passagers et l'exception contrôlée.

## Vérification

Les fichiers sont prévus pour Maven/JUnit 5. Les tests ont également été compilés et exécutés dans une vérification locale avec les assertions essentielles de JUnit reproduites ; ce n'est pas une exécution Maven/JUnit officielle.
