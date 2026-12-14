<div align="center">

# 🚌 Simulation de transports en commun

### Simulation d'un autobus et de passagers en Java

**Projet universitaire · Java · Programmation orientée objet · Conception et tests**

![Java](https://img.shields.io/badge/Java-17-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Maven](https://img.shields.io/badge/Build-Maven-C71A36?style=for-the-badge&logo=apachemaven&logoColor=white)
![Architecture](https://img.shields.io/badge/Architecture-POO-6A5ACD?style=for-the-badge)
![Tests](https://img.shields.io/badge/Tests-75%2F75%20valid%C3%A9s-2E8B57?style=for-the-badge)

Une simulation Java du fonctionnement d'un **autobus**, de l'occupation des places et des interactions avec différents profils de **passagers**.

**3 profils de passagers · 5 étapes de développement · 75 tests JUnit validés · Diagrammes UML**

[Architecture](#-architecture-logicielle) · [Fonctionnalités](#-fonctionnalités) · [Installation](#-installation-et-exécution) · [Tests](#-tests-et-validation)

</div>

---

## 📐 Aperçu du projet

<div align="center">
  <img src="docs/architecture-partie5.png" alt="Diagramme UML de l'architecture finale du projet" width="850">
  <p><em>Architecture finale : autobus, interfaces, classe abstraite et différents profils de passagers.</em></p>
</div>

---

## 🎯 Présentation du projet

**Simulation de transports en commun** est un projet universitaire réalisé dans le cadre de la **Licence 3 MIASHS — parcours Informatique et SHS**, à l'**Université Toulouse – Jean-Jaurès**.

L'objectif est de construire progressivement une simulation permettant de gérer un autobus, ses places assises et debout, ainsi que les décisions des passagers au cours d'un trajet. Le projet met en pratique les principes de **programmation orientée objet**, notamment l'encapsulation, les interfaces, l'héritage, le polymorphisme et la factorisation du code.

Le développement se déroule en **cinq parties** qui font évoluer la conception et sa validation.

## ✨ Fonctionnalités

| Domaine | Fonctionnalités |
|---|---|
| **Autobus** | Gestion des places assises et debout, de l'occupation et des arrêts |
| **Passagers** | Identité, destination et état : dehors, assis ou debout |
| **Montée et descente** | Contrôle des capacités disponibles et sortie à destination |
| **Changement de place** | Comportements différents selon le profil du passager |
| **Robustesse** | Vérification des paramètres et gestion des situations invalides |
| **Validation** | Tests unitaires et tests utilisant des objets faussaires |
| **Documentation** | Diagrammes UML, Javadoc, comptes rendus et vérifications |

### Trois profils de passagers

| Profil | Comportement |
|---|---|
| **Standard** | Privilégie une place assise, accepte une place debout si nécessaire et cherche à se lever un arrêt avant sa destination. |
| **Stressé** | Monte seulement si une place assise est disponible et cherche à se lever à partir de trois arrêts avant sa destination. |
| **Lunatique** | Privilégie la position debout et cherche à changer de position à chaque arrêt lorsque c'est possible. |

### Ce qui distingue le projet

- **Architecture évolutive** développée en cinq étapes.
- **Code mutualisé** dans `PassagerAbstrait` pour éviter les répétitions.
- **Comportements spécialisés** sans dupliquer toute la logique de gestion des arrêts.
- **Objets faussaires** pour tester les interactions de manière isolée.
- **75 tests JUnit exécutés avec succès**, sans échec ni erreur lors de la validation du 14 décembre 2026.

---

## 🛠️ Stack technique

| Technologie | Utilisation |
|---|---|
| **Java 17** | Logique métier et programmation orientée objet |
| **Apache Maven 3.10.3** | Compilation, gestion des dépendances et exécution des tests |
| **JUnit 5** | Tests unitaires automatisés |
| **UML / Graphviz** | Représentation de l'architecture et des relations entre classes |
| **Javadoc** | Documentation technique des composants |
| **Git / GitHub** | Versionnement et publication du projet |

**Concepts abordés :** `Encapsulation` · `Interfaces` · `Héritage` · `Polymorphisme` · `Classes abstraites` · `Exceptions` · `Refactorisation` · `Tests unitaires`

---

## 🏗️ Architecture logicielle

### Principaux composants

| Composant | Rôle |
|---|---|
| `Autobus` | Gère les places, les passagers et les arrêts |
| `PassagerAbstrait` | Centralise l'état et les opérations communes aux passagers |
| `PassagerStandard` | Détermine les décisions du profil standard |
| `PassagerStresse` | Détermine les décisions du profil stressé |
| `PassagerLunatique` | Détermine les décisions du profil lunatique |
| `EtatPassager` | Représente les états possibles d'un passager |
| `JaugeNaturel` | Modélise une jauge de capacité |
| `Usager` / `Transport` | Exposent les contrats d'utilisation des passagers et des transports |
| `UsagerInvalideException` | Signale des opérations invalides concernant les usagers |

### Factorisation des comportements

La classe `PassagerAbstrait` regroupe le fonctionnement commun à tous les passagers. Les classes spécialisées définissent leur stratégie grâce aux méthodes `choixPlaceMontee()` et `choixChangerPlace()`.

Cette organisation illustre le principe du **patron Template Method** : une séquence générale est définie dans la classe parente, tandis que certaines étapes sont personnalisées dans les sous-classes.

### Arborescence du projet

```text
simulation-transports-en-commun/
├── src/
│   ├── main/java/
│   │   ├── Simple.java
│   │   └── tec/
│   │       ├── Autobus.java
│   │       ├── Bus.java
│   │       ├── EtatPassager.java
│   │       ├── IJauge.java
│   │       ├── JaugeNaturel.java
│   │       ├── Passager.java
│   │       ├── PassagerAbstrait.java
│   │       ├── PassagerStandard.java
│   │       ├── PassagerStresse.java
│   │       ├── PassagerLunatique.java
│   │       ├── Transport.java
│   │       ├── Usager.java
│   │       └── UsagerInvalideException.java
│   └── test/java/tec/
│       ├── AutobusTest.java
│       ├── EtatPassagerTest.java
│       ├── JaugeNaturelTest.java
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
├── .gitignore
├── pom.xml
└── README.md
```

---

## 🚀 Installation et exécution

### 1. Prérequis

- **Java JDK 17** ou version compatible supérieure.
- **Apache Maven** accessible depuis le terminal.

### 2. Cloner le dépôt

```bash
git clone https://github.com/Caze1127/simulation-transports-en-commun.git
cd simulation-transports-en-commun
```

### 3. Compiler le projet

```bash
mvn clean compile
```

### 4. Lancer la démonstration

```bash
java -cp target/classes Simple
```

Le fichier `Simple.java` présente un scénario avec un autobus et trois passagers, pour observer l'évolution du nombre de places occupées ainsi que la montée et la descente des usagers.

---

## 🧪 Tests et validation

La suite de tests repose sur **JUnit 5** et s'exécute avec **Maven Surefire**.

### Lancer tous les tests

```bash
mvn clean test
```

### Résultat vérifié — 14 décembre 2026

| Indicateur | Résultat |
|---|---:|
| **Tests exécutés** | **75** |
| **Tests réussis** | **75** |
| Échecs | 0 |
| Erreurs | 0 |
| Tests ignorés | 0 |
| Compilation | **Réussie** |
| Résultat Maven | **BUILD SUCCESS** |

```text
Tests run: 75, Failures: 0, Errors: 0, Skipped: 0
BUILD SUCCESS
```

**Environnement de validation :** OpenJDK Temurin 17.0.19, Apache Maven 3.10.3, JUnit 5, Windows 11.

Les tests couvrent notamment les capacités de l'autobus, les états des passagers, les comportements spécialisés, les exceptions et les interactions simulées avec des objets faussaires.

> Les résultats ci-dessus correspondent à une exécution locale réelle de `mvn clean test` le 14 décembre 2026. Ils ne représentent pas, à ce stade, une validation automatique par GitHub Actions.

---

## 📈 Évolution du projet

| Partie | Axe de travail |
|---|---|
| **Partie 1** | États, jauges et premiers tests |
| **Partie 2** | Interfaces et premières classes du système |
| **Partie 3** | Interactions entre autobus et passagers, objets faussaires |
| **Partie 4** | Exceptions et amélioration de l'encapsulation |
| **Partie 5** | Héritage, classes abstraites, factorisation et profils spécialisés |

---

## 📚 Documentation

| Ressource | Contenu |
|---|---|
| [Diagramme UML final](docs/architecture-partie5.png) | Architecture de la dernière version |
| [Comptes rendus](docs/comptes-rendus/) | Suivi des différentes parties |
| [Vérifications](docs/verifications/) | Documents de contrôle et de validation |
| [Javadoc — Partie 5](docs/javadoc-partie5/index.html) | Documentation technique générée |

---

## 🎓 Contexte du projet

Projet universitaire de programmation orientée objet fondé sur un énoncé et des fichiers de départ fournis dans le cadre du cours. Certaines étapes de développement, de vérification et de documentation ont bénéficié d'une assistance par intelligence artificielle.

Le dépôt a une finalité **pédagogique et de présentation technique**. Il ne constitue pas un logiciel connecté à un réseau de transport réel.

<div align="center">

---

**Projet Java · Programmation orientée objet · Tests JUnit · Université Toulouse – Jean-Jaurès**

</div>
