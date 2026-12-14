# Compte rendu — TEC, partie 2

## 1. Expression des besoins

Le framework simule les montées, déplacements et sorties de passagers d'un transport à une succession d'arrêts numérotés. Le client manipule deux abstractions : `Usager` et `Transport`. Le transport possède des capacités distinctes pour les places assises et debout. Les passagers ont un nom, une destination et un comportement.

## 2. Première spécification

### 2.1 PassagerStandard

Un passager standard demande en priorité une place assise ; si aucune n'est disponible, il demande une place debout ; si le bus est complet, il reste dehors. À chaque nouvel arrêt, il vérifie s'il est arrivé à sa destination et demande alors à sortir. Ses états sont représentés par `EtatPassager`.

### 2.2 Autobus

`Autobus` conserve les passagers actuellement présents et utilise deux instances de `JaugeNaturel` pour suivre l'occupation des places assises et debout. L'incrémentation et la décrémentation accompagnent les montées, sorties et changements de place. `allerArretSuivant()` notifie chaque passager présent.

### 2.3 Dépendances entre classes

**Question 1 — Quelles méthodes d'Autobus sont utilisées par `monterDans()` ?** Le diagramme de séquence prévoit `aPlaceAssise()`, `demanderPlaceAssise()`, `aPlaceDebout()` et `demanderPlaceDebout()`. Les appels passent par l'interface interne `Bus`.

**Question 2 — Quelle méthode d'Autobus est utilisée par `demanderPlaceAssise()` ?** Elle s'appuie sur `aPlaceAssise()` pour contrôler la disponibilité d'un siège avant de faire accepter la place au passager.

**Dépendance réciproque :** `Autobus` invoque les méthodes des `Passager` (`nouvelArret()`, `accepterPlaceAssise()`, `accepterPlaceDebout()`, `accepterSortie()`), tandis que `PassagerStandard` fait des demandes au `Bus`. Les interfaces permettent de réduire la dépendance aux classes concrètes.

## 3. Première itération : tout doit compiler

### 3.1 Paquetage tec

Les quatre interfaces `Usager`, `Transport`, `Passager` et `Bus`, ainsi que `UsagerInvalideException`, proviennent des fichiers sources fournis. Les interfaces `Usager` et `Transport` sont publiques. `Passager` et `Bus` sont limitées au paquetage. Le programme client `Simple` n'appartient pas à `tec`.

### 3.2 Compilation de l'existant

Les sources initiales ont été reprises. Les classes concrètes manquantes ont été ajoutées pour que `Simple` puisse être compilé.

### 3.3 Ajout des classes

`EtatPassager` et `JaugeNaturel` se trouvent maintenant dans `tec` et n'ont pas de modificateur `public` : elles ne sont donc accessibles qu'aux classes du même paquetage. Leur rôle est respectivement de représenter l'état d'un passager et de compter des places avec des seuils.

### 3.4 Nouvelles classes

`PassagerStandard implements Usager, Passager` et `Autobus implements Transport, Bus`. Les deux classes disposent de constructeurs publics aux paramètres attendus. Elles contiennent les méthodes de leurs interfaces avec documentation Javadoc.

**Remarque :** l'énoncé demande une version minimale avec des corps vides. Pour fournir un exemple utilisable, le projet joint va plus loin et implémente déjà le comportement standard.

**Tests proposés :** `EtatPassagerTest`, `JaugeNaturelTest`, `PassagerStandardTest`, `AutobusTest`. Ils vérifient les états, les seuils, les montées, la disponibilité, les sorties et les changements de place.

### 3.4.1 Test d'intégration

La classe client `Simple` est conservée. Elle vérifie la montée de trois passagers, le déplacement du bus sur cinq arrêts et la descente aux destinations. La sortie a été comparée à celle écrite en commentaire du fichier client.

### 3.5 Fin de l'itération

La compilation `javac` et l'exécution du programme `Simple` ont été vérifiées avec succès dans l'environnement de préparation. Les méthodes de tests JUnit 5 sont fournies mais leur exécution avec le lanceur JUnit/Maven n'a pas été vérifiée dans cet environnement.

## 4. Architecture UML

Le diagramme du dossier `docs/architecture-tec.png` représente les interfaces publiques, les interfaces internes et les classes concrètes. Le fichier source est `docs/architecture-tec.dot`.
