# 🚌 Simulation de transports en commun

### Simulation orientée objet d'un réseau de transport en Java

**Projet universitaire · Java · Programmation orientée objet · Architecture évolutive**

![Java](https://img.shields.io/badge/Java-17%2B-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Maven](https://img.shields.io/badge/Build-Maven-C71A36?style=for-the-badge&logo=apachemaven&logoColor=white)
![Architecture](https://img.shields.io/badge/Architecture-POO-6A5ACD?style=for-the-badge)
![Tests](https://img.shields.io/badge/Tests-JUnit%205-25A162?style=for-the-badge)

Un projet Java simulant les interactions entre **autobus, passagers et arrêts**, avec une architecture fondée sur l'héritage, le polymorphisme, la gestion des exceptions et la factorisation des tests.

**3 profils de passagers · 5 étapes de développement · Architecture UML · Tests automatisés**

[📐 Architecture](#️-architecture-logicielle) · [✨ Fonctionnalités](#-fonctionnalités) · [🚀 Installation](#-installation-et-exécution) · [🧪 Tests](#-tests-et-validation)

---

## 📐 Aperçu du projet

### Architecture UML

![Diagramme de classes — Simulation de transports en commun](docs/architecture-partie5.png)

*Diagramme de classes de l'architecture finale, intégrant l'héritage, les interfaces et les différents comportements des passagers.*

---

## 🎯 Présentation du projet

**Simulation de transports en commun** est un projet développé dans le cadre de la **Licence 3 MIASHS — parcours Informatique et SHS**, à l'**Université Toulouse – Jean-Jaurès**.

L'objectif est de modéliser le fonctionnement d'un système de transport en commun tout en appliquant les principes de conception logicielle et de programmation orientée objet.

Le système permet de gérer les passagers d'un autobus, leurs déplacements entre les arrêts et leurs changements de position selon leur comportement.

Le développement a été organisé en **cinq étapes successives**, permettant de faire évoluer progressivement l'architecture du projet, depuis les premières classes jusqu'à une conception reposant sur l'abstraction et la réutilisation du code.

---

## ✨ Fonctionnalités

| Domaine | Fonctionnalités principales |
|---|---|
| **Autobus** | Gestion du nombre de places assises et debout et suivi de leur occupation |
| **Passagers** | Création des passagers, suivi de leur état et de leur destination |
| **Déplacements** | Montée, sortie et changement de place pendant le trajet |
| **Arrêts** | Progression de l'autobus et traitement des actions à chaque arrêt |
| **Comportements** | Trois profils de passagers possédant des stratégies différentes |
| **Exceptions** | Détection des paramètres invalides et des situations incohérentes |
| **Tests** | Tests unitaires, objets faussaires et tests d'intégration |
| **Documentation** | Diagrammes UML, Javadoc et comptes rendus techniques |

### Les trois profils de passagers

| Profil | Comportement |
|---|---|
| **Standard** | Privilégie une place assise, accepte une place debout et se lève avant sa destination |
| **Stressé** | Monte uniquement si une place assise est disponible et souhaite se lever à l'approche de sa destination |
| **Lunatique** | Privilégie une place debout et cherche à changer de position à chaque arrêt |

### Ce qui distingue le projet

- **Architecture évolutive** construite progressivement à travers cinq étapes.
- **Factorisation des comportements** grâce à une classe abstraite commune.
- **Extensibilité** permettant d'ajouter de nouveaux profils de passagers.
- **Gestion des erreurs** à l'aide d'exceptions contrôlées et non contrôlées.
- **Tests indépendants** grâce à l'utilisation d'objets faussaires.
- **Documentation technique** accompagnant l'évolution de l'architecture.

---

## 🛠️ Stack technique

| Technologie | Rôle |
|---|---|
| **Java** | Programmation orientée objet et logique métier |
| **Maven** | Gestion des dépendances et compilation |
| **JUnit 5** | Tests unitaires et validation des comportements |
| **UML** | Modélisation des classes et de leurs relations |
| **Javadoc** | Documentation des classes et méthodes |
| **Git / GitHub** | Versionnement et publication du projet |

### Concepts mis en pratique

`Encapsulation` · `Interfaces` · `Héritage` · `Polymorphisme` · `Classes abstraites` · `Exceptions` · `TDD` · `Refactorisation`

---

## 🏗️ Architecture logicielle

Le système s'appuie sur une séparation entre les abstractions publiques, la logique métier et les comportements spécialisés.

### Principales classes

| Classe | Responsabilité |
|---|---|
| `Autobus` | Gérer le transport, les capacités et les arrêts |
| `PassagerAbstrait` | Factoriser l'état et les comportements communs |
| `PassagerStandard` | Implémenter le comportement standard |
| `PassagerStresse` | Implémenter le comportement stressé |
| `PassagerLunatique` | Implémenter le comportement lunatique |
| `EtatPassager` | Représenter l'état d'un passager |
| `JaugeNaturel` | Suivre l'occupation d'une capacité |
| `Usager` / `Transport` | Définir les interfaces publiques |
| `UsagerInvalideException` | Signaler les erreurs liées aux usagers |

### Patrons de conception

**Template Method**

La classe abstraite `PassagerAbstrait` définit le déroulement général des opérations. Les sous-classes personnalisent leurs choix à travers `choixPlaceMontee()` et `choixChangerPlace()`.

**Factory Method**

Les tests utilisent `creerPassager()` pour instancier différents types de passagers tout en réutilisant les mêmes scénarios de validation.

### Organisation des fichiers

```text
simulation-transports-en-commun/
├── src/
│   ├── main/java/
│   │   ├── Simple.java
│   │   └── tec/
│   │       ├── Autobus.java
│   │       ├── PassagerAbstrait.java
│   │       ├── PassagerStandard.java
│   │       ├── PassagerStresse.java
│   │       ├── PassagerLunatique.java
│   │       ├── EtatPassager.java
│   │       ├── JaugeNaturel.java
│   │       └── ...
│   └── test/java/tec/
│       ├── AutobusTest.java
│       ├── PassagerAbstraitTest.java
│       ├── PassagerStandardTest.java
│       ├── PassagerStresseTest.java
│       ├── PassagerLunatiqueTest.java
│       └── ...
├── docs/
│   ├── comptes-rendus/
│   ├── verifications/
│   ├── javadoc-partie4/
│   ├── javadoc-partie5/
│   ├── architecture-partie3.png
│   ├── architecture-partie4.png
│   └── architecture-partie5.png
├── pom.xml
├── .gitignore
└── README.md
```

---

## 🚀 Installation et exécution

### 1. Prérequis

- Java JDK 17 ou supérieur
- Apache Maven
- Un environnement de développement Java (VS Code, IntelliJ IDEA ou équivalent)

### 2. Cloner le dépôt

```bash
git clone https://github.com/Caze1127/simulation-transports-en-commun.git
cd simulation-transports-en-commun
```

### 3. Compiler le projet

```bash
mvn clean compile
```

### 4. Lancer la simulation

```bash
java -cp target/classes Simple
```

Le programme `Simple.java` contient un scénario de démonstration permettant d'observer les interactions entre un autobus et plusieurs passagers.

---

## 🧪 Tests et validation

Le projet utilise **JUnit 5** et applique une démarche de développement guidé par les tests (*Test-Driven Development*).

Les vérifications couvrent différents scénarios :

| Catégorie | Objectif |
|---|---|
| **États** | Vérifier les états possibles des passagers et des jauges |
| **Capacités** | Contrôler l'occupation des places assises et debout |
| **Interactions** | Tester les échanges entre les passagers et l'autobus |
| **Exceptions** | Vérifier la détection des situations invalides |
| **Comportements** | Tester les spécificités des trois profils |
| **Non-régression** | Vérifier que les refactorisations préservent les fonctionnalités |

### Exécuter les tests

Depuis la racine du projet :

```bash
mvn clean test
```

Les tests sont organisés dans `src/test/java/tec/`.

> **Validation :** le projet dispose de tests JUnit et de vérifications locales documentées. Leur exécution complète avec le moteur officiel JUnit 5 reste à confirmer.

---

## 📈 Évolution du projet

Le développement s'est organisé en cinq parties complémentaires.

| Étape | Réalisation | Concepts abordés |
|---|---|---|
| **Partie 1** | Gestion des états et des jauges | Tests unitaires, TDD |
| **Partie 2** | Création des abstractions et des classes principales | Interfaces, architecture UML |
| **Partie 3** | Interactions entre autobus et passagers | Objets faussaires, stockage |
| **Partie 4** | Gestion des erreurs et amélioration du code | Exceptions, encapsulation |
| **Partie 5** | Nouveaux profils et factorisation | Héritage, polymorphisme, Template Method |

L'objectif de cette progression est de passer d'une implémentation simple à une **architecture plus modulaire, réutilisable et extensible**.

---

## 📚 Documentation

Les documents techniques sont disponibles dans le répertoire `docs/`.

| Ressource | Contenu |
|---|---|
| [Architecture finale](docs/architecture-partie5.png) | Diagramme UML de la dernière itération |
| [Comptes rendus](docs/comptes-rendus/) | Explications et réponses aux différentes parties |
| [Vérifications](docs/verifications/) | Résultats des contrôles réalisés |
| [Javadoc](docs/javadoc-partie5/index.html) | Documentation des principales classes Java |

---

## 🔐 Contexte et limites

Ce projet est une **simulation logicielle** : il ne communique pas avec un réseau de transport réel.

Il a été développé dans un contexte universitaire, à partir de spécifications et de fichiers de départ fournis par l'enseignant, avec une assistance IA pour certaines implémentations, adaptations et documentations.

Les fichiers publiés doivent respecter les droits de diffusion applicables aux supports de cours.

---

*Projet universitaire — Programmation orientée objet en Java · Université Toulouse – Jean-Jaurès* 