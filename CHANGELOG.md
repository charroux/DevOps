# 📝 CHANGELOG

Tous les changements remarquables de ce projet sont documentés dans ce fichier.

Le format est basé sur [Keep a Changelog](https://keepachangelog.com/en/1.0.0/).

## [1.0.0] - 2026-03-06

### 🎉 Première version complète

#### Added
- ✨ Classe d'entité JPA `Car` avec champs plateNumber, brand, price
  - Annotations de validation (@NotBlank, @Positive, etc.)
  - Lombok pour réduire le boilerplate code
  - Support pour le champ `available` (indicateur de disponibilité)

- 🔌 Interface `CarRepository` héritant de `JpaRepository`
  - Méthode personnalisée `findByAvailableTrue()`
  - Support pour les requêtes génériques de Spring Data

- 💼 Classe `CarService` avec logique métier
  - Méthode `getCars()`: Récupérer toutes les voitures
  - Méthode `getCar(Long id)`: Récupérer une voiture par ID
  - Méthode `rentCar(Long id)`: Louer une voiture
  - Gestion des erreurs avec exceptions personnalisées

- 🌐 Classe `CarController` exposant les endpoints REST
  - GET `/api/cars`: Récupérer toutes les voitures
  - GET `/api/cars/{id}`: Récupérer une voiture spécifique
  - POST `/api/cars/{id}/rent`: Louer une voiture
  - Gestion appropriée des codes HTTP (200, 400, 404)

- 🐳 Dockerfile pour containerisation
  - Multi-stage build pour optimisation
  - Image de base lightweight `openjdk:21-jdk-slim`
  - Support pour la production

- 🐳 Dockerfile.optimized pour performances avancées
  - Utilisation d'Alpine
  - Health checks intégrés
  - User non-root pour sécurité
  - Cache des dépendances Gradle

- 📦 docker-compose.yml
  - Service car-rentals configurable
  - Exposition du port 8080
  - Variables d'environnement

- 📚 Documentation Complète
  - `README.md`: Documentation principale avec API endpoints
  - `GETTING_STARTED.md`: Guide de démarrage (5 minutes)
  - `DOCKER_GUIDE.md`: Guide détaillé pour Docker (4 phases)
  - `EXERCISES.md`: Exercices progressifs (Niveau 1-5)
  - `CUSTOMIZATION.md`: Guide d'extension du projet
  - `BEST_PRACTICES.md`: Standards et conventions de code
  - `PROJECT_MANIFEST.md`: Manifest complet du projet

- 🧪 Tests Complets
  - `CarServiceTest.java`: Tests unitaires pour le service
    - Test getCars()
    - Test getCar() avec ID valide et invalide
    - Test rentCar() avec voiture disponible
    - Test rentCar() avec voiture indisponible
    - Test rentCar() avec voiture inexistante
  
  - `CarControllerTest.java`: Tests du contrôleur REST
    - Tests GET /api/cars
    - Tests GET /api/cars/{id}
    - Tests POST /api/cars/{id}/rent
    - Validation des codes HTTP
  
  - `CarRentalsApplicationIntegrationTest.java`: Tests E2E
    - Cycle de vie complet d'une location
    - Tests de validation des données
    - Scénarios multi-locations

- 🛠️ Outillage et Automatisation
  - `Makefile` avec 30+ commandes utiles
    - Commandes build, test, run
    - Commandes Docker et docker-compose
    - Commandes de database et réseaux
  
  - `setup.sh`: Script d'initialisation
    - Vérification des dépendances
    - Configuration du projet
    - Messages d'aide
  
  - VS Code Configuration
    - `.vscode/settings.json`: Settings pour Java
    - `.vscode/launch.json`: Configuration debug
    - `.vscode/extensions.json`: Extensions recommandées
  
  - `.devcontainer/devcontainer.json`: Dev Container pour remote development

- 📄 Configuration
  - `build.gradle`: Dépendances et configuration Gradle
    - Spring Boot 3.2.0
    - Spring Data JPA
    - Database H2
    - Lombok
    - JUnit 5
  
  - `settings.gradle`: Configuration du projet Gradle
  
  - `src/main/resources/application.properties`: Configuration Spring
    - Configuration H2 en mémoire
    - Configuration Hibernate
    - Configuration logging
  
  - `src/main/resources/data.sql`: Données initiales
    - 8 voitures pré-chargées

- 🔒 Fichiers d'Exclusion
  - `.gitignore`: Exclusions Git
  - `.dockerignore`: Fichiers à ignorer lors du build Docker

#### Fixed
- N/A (première version)

#### Changed
- N/A (première version)

#### Deprecated
- N/A (première version)

#### Removed
- N/A (première version)

#### Security
- Utilisation d'annotations de validation (@NotBlank, @Positive)
- Gestion appropriée des erreurs
- Non-exposition de détails techniques sensibles dans les réponses HTTP

---

## [Upcoming] - À Venir

### Planifié pour v1.1.0
- [ ] Ajouter entité `Reservation`
- [ ] Support de PostgreSQL
- [ ] API documentation avec Swagger
- [ ] Spring Security avec JWT
- [ ] Caching avec Spring Cache

### Planifié pour v1.2.0
- [ ] Métriques avec Micrometer
- [ ] Logging centralisé
- [ ] Tracing distribué
- [ ] Health checks avancés

### Planifié pour v2.0.0
- [ ] Kubernetes deployment
- [ ] CI/CD pipeline
- [ ] Monitoring avec Prometheus/Grafana
- [ ] Event-driven architecture

---

## Types de Versions

Nous utilisons [Semantic Versioning](https://semver.org/) pour numéroter les versions:
- **MAJOR**: Changements incompatibles
- **MINOR**: Nouvelles fonctionnalités compatibles
- **PATCH**: Correctifs de bugs

---

## Comment Contribuer

Pour contribuer au projet:

1. Fork le projet
2. Créer une branche feature (`git checkout -b feature/AmazingFeature`)
3. Commit vos changements (`git commit -m 'Add some AmazingFeature'`)
4. Push to the branch (`git push origin feature/AmazingFeature`)
5. Ouvrir une Pull Request

---

## Conventions de Changelog

Nous utilisons les catégories suivantes:

- **Added**: Nouvelles fonctionnalités
- **Changed**: Changements de fonctionnalités existantes
- **Deprecated**: Fonctionnalités en dépréciation
- **Removed**: Fonctionnalités supprimées
- **Fixed**: Correctifs de bugs
- **Security**: Correctifs de sécurité

---

## Historique des Releases

### v1.0.0 (2026-03-06)
- 🎉 Version initiale complète
- Toutes les features demandées implmentées
- Documentation exhaustive
- Tests complets
- Docker et docker-compose
- Prêt pour l'enseignement

---

*Pour plus de détails, consultez [PROJECT_MANIFEST.md](PROJECT_MANIFEST.md)*
