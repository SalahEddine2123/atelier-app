# Application de Gestion d'Atelier de Menuiserie

Une application Android complète pour gérer votre atelier de fabrication de meubles.

## Fonctionnalités

### 1. Gestion des Projets
- Créer et suivre vos projets de menuiserie
- Suivi du statut (Planification, En cours, Terminé, etc.)
- Gestion du budget et des coûts réels
- Association avec les clients

### 2. Gestion des Matériaux
- Inventaire des matériaux (bois, métal, verre, tissu, cuir, quincaillerie, finitions)
- Suivi des quantités et des prix
- Gestion des fournisseurs
- Calcul automatique des coûts totaux

### 3. Gestion des Tâches
- Création de tâches par projet
- Priorités (Basse, Moyenne, Haute, Urgente)
- Assignation aux membres de l'équipe
- Suivi du temps estimé vs réel

### 4. Gestion des Outils
- Inventaire complet des outils
- Catégories (outils électriques, manuels, de coupe, etc.)
- Suivi de la disponibilité
- État des outils (Excellent, Bon, Moyen, Mauvais, À réparer)
- Localisation dans l'atelier

### 5. Gestion des Clients
- Base de données clients
- Coordonnées complètes
- Historique des projets

## Architecture Technique

- **Langage**: Kotlin
- **UI**: Jetpack Compose (Material Design 3)
- **Base de données**: Room (SQLite)
- **Architecture**: MVVM avec Repository pattern
- **Navigation**: Navigation Compose

## Structure du Projet

```
app/
├── src/main/java/com/example/furnitureworkshop/
│   ├── data/
│   │   ├── Dao.kt (Data Access Objects)
│   │   └── AppDatabase.kt
│   ├── model/
│   │   ├── Project.kt
│   │   ├── Material.kt
│   │   ├── Task.kt
│   │   ├── Tool.kt
│   │   └── Client.kt
│   ├── ui/
│   │   ├── screens/
│   │   │   ├── ProjectsScreen.kt
│   │   │   ├── MaterialsScreen.kt
│   │   │   ├── TasksScreen.kt
│   │   │   ├── ToolsScreen.kt
│   │   │   ├── ClientsScreen.kt
│   │   │   └── Navigation.kt
│   │   └── theme/
│   │       ├── Color.kt
│   │       ├── Theme.kt
│   │       └── Type.kt
│   └── MainActivity.kt
└── build.gradle.kts
```

## Installation

### Prérequis
- Android Studio Hedgehog (2023.1.1) ou version ultérieure
- JDK 17
- SDK Android API 34
- Minimum SDK: API 24 (Android 7.0)

### Étapes
1. Ouvrez Android Studio
2. Sélectionnez "Open an Existing Project"
3. Naviguez vers le dossier `FurnitureWorkshopApp`
4. Laissez Gradle synchroniser les dépendances
5. Exécutez l'application sur un émulateur ou appareil physique

## Utilisation

### Écrans Principaux

L'application dispose d'une barre de navigation inférieure avec 5 sections:

1. **Projets** - Vue d'ensemble de tous vos projets
2. **Matériaux** - Inventaire et gestion des matériaux
3. **Tâches** - Liste des tâches à accomplir
4. **Outils** - Gestion du parc d'outils
5. **Clients** - Base de données clients

### Ajout de Données

Chaque écran dispose d'un bouton flottant (+) pour ajouter de nouveaux éléments.

### Filtres

- **Projets**: Filtrer par statut
- **Matériaux**: Filtrer par type
- **Tâches**: Filtrer par statut
- **Outils**: Filtrer par catégorie et disponibilité

## Personnalisation

### Couleurs
Le thème utilise des couleurs inspirées du bois et de la nature:
- Marron bois (#8B4513) - Couleur principale
- Bois clair (#DEB887) - Couleur secondaire
- Vert forêt (#228B22) - Accent
- Blanc crème (#FFFDD0) - Fond

### Base de Données
La base de données est stockée localement sur l'appareil dans le fichier `furniture_workshop_database`.

## Perspectives d'Amélioration

- [ ] Ajout de formulaires pour créer/modifier des éléments
- [ ] Export des données en PDF/Excel
- [ ] Synchronisation cloud
- [ ] Photos des projets
- [ ] Notifications pour les échéances
- [ ] Mode multi-utilisateurs
- [ ] Statistiques et rapports
- [ ] Intégration avec des fournisseurs

## Licence

Ce projet est open source et peut être modifié selon vos besoins.

## Support

Pour toute question ou problème, veuillez créer une issue dans le dépôt.
