# 📚 Index et Navigation

Bienvenue dans le projet **Car Rentals Microservice**! Ce guide facilite la navigation dans la documentation.

---

## 🚀 Démarrage Rapide (Lire en Premier)

Pour commencer en 5 minutes:
1. **[GETTING_STARTED.md](GETTING_STARTED.md)** ← Commencez ici!
2. Exécutez: `make run`
3. Visitez: `http://localhost:8080/api/cars`

---

## 📖 Documentation Complète

### Pour les Étudiants

| Document | Durée | Contenu |
|----------|-------|---------|
| **[GETTING_STARTED.md](GETTING_STARTED.md)** | 5 min | Démarrage ultra-rapide, premier test |
| **[README.md](README.md)** | 15 min | Vue d'ensemble, API endpoints, concepts |
| **[DOCKER_GUIDE.md](DOCKER_GUIDE.md)** | 30 min | Guide Docker détaillé avec 5 phases |
| **[EXERCISES.md](EXERCISES.md)** | 4 semaines | Exercices progressifs (Niveau 1-5) |
| **[CUSTOMIZATION.md](CUSTOMIZATION.md)** | Variable | Comment modifier et étendre le projet |
| **[BEST_PRACTICES.md](BEST_PRACTICES.md)** | 20 min | Standards de code et conventions |

### Pour les Instructeurs

| Document | Contenu |
|----------|---------|
| **[PROJECT_MANIFEST.md](PROJECT_MANIFEST.md)** | Structure complète du projet, statistiques |
| **[CHANGELOG.md](CHANGELOG.md)** | Historique des versions, roadmap |
| **[INDEX.md](INDEX.md)** | Ce document |

---

## 🎓 Parcours d'Apprentissage par Semaine

### Semaine 1: Les Fondamentaux
**Durée**: 5-10 heures

1. Lire [GETTING_STARTED.md](GETTING_STARTED.md) (5 min)
2. Lancer l'application avec `make run`
3. Tester les 3 endpoints REST
4. Lire [README.md](README.md) sections "Architecture en Couches"
5. Kompléter [EXERCISES.md](EXERCISES.md) Niveau 1 (Questions de compréhension)
6. Lire le code source:
   - `src/main/java/com/carrentals/entities/Car.java`
   - `src/main/java/com/carrentals/services/CarService.java`
   - `src/main/java/com/carrentals/controllers/CarController.java`

**Objectifs:**
- [ ] Comprendre l'architecture en couches
- [ ] Identifier les rôles de chaque classe
- [ ] Expliquer le flux d'une requête HTTP
- [ ] Mapper les dépendances entre classes

---

### Semaine 2: Spring Boot et REST API
**Durée**: 8-12 heures

1. Lire [EXERCISES.md](EXERCISES.md) Niveau 2
2. Modifier l'entité `Car`:
   - Ajouter un champ `color`
   - Ajouter validation avec annotations
3. Créer de nouveaux endpoints:
   - PUT `/api/cars/{id}` pour modifier une voiture
   - DELETE `/api/cars/{id}` pour supprimer une voiture
4. Écrire des tests pour les nouveaux endpoints
5. Consulter [BEST_PRACTICES.md](BEST_PRACTICES.md) pour les standards

**Objectifs:**
- [ ] Modifier une entité JPA
- [ ] Créer de nouveaux endpoints
- [ ] Écrire des tests unitaires
- [ ] Valider les données d'entrée

---

### Semaine 3: Docker et Containerization
**Durée**: 10-15 heures

1. Lire [DOCKER_GUIDE.md](DOCKER_GUIDE.md) Phase 1-3
2. Construire l'image Docker: `make docker-build`
3. Lancer le conteneur: `make docker-run`
4. Utiliser docker-compose: `make compose-up`
5. Optimiser le Dockerfile (voir Phase 5 dans [DOCKER_GUIDE.md](DOCKER_GUIDE.md))
6. Exécuter [EXERCISES.md](EXERCISES.md) Niveau 4 (Docker)

**Objectifs:**
- [ ] Comprendre les conteneurs Docker
- [ ] Construire une image Docker optimisée
- [ ] Utiliser docker-compose
- [ ] Gérer les logs des conteneurs

---

### Semaine 4: Projet Final et Extensions
**Durée**: 12-20 heures

Choisir l'une des options:

**Option A: PostgreSQL**
- Lire [CUSTOMIZATION.md](CUSTOMIZATION.md) "Changer la Base de Données"
- Configurer PostgreSQL
- Migrer les données de H2
- Tester avec le nouveau driver

**Option B: Ajouter l'entité Reservation**
- Lire [CUSTOMIZATION.md](CUSTOMIZATION.md) "Créer une Nouvelle Entité"
- Créer l'entité Reservation
- Implémenter le service et le contrôleur
- Écrire les tests

**Option C: Sécurité avec Spring Security**
- Lire [CUSTOMIZATION.md](CUSTOMIZATION.md) "Configurer la Sécurité"
- Ajouter Spring Security
- Implémenter l'authentification JWT
- Protéger les endpoints

**Option D: Monitoring avec Actuator**
- Lire [CUSTOMIZATION.md](CUSTOMIZATION.md) "Monitorer l'Application"
- Ajouter Spring Boot Actuator
- Configurer les métriques
- Créer des health checks personnalisés

---

## 🛠️ Commandes Rapides

```bash
# Compilation & Tests
make help                # Voir toutes les commandes
make build              # Compiler
make test               # Tester
make run                # Lancer l'application

# Docker
make docker-build       # Construire l'image
make compose-up         # Lancer avec docker-compose
make compose-down       # Arrêter les services

# Utilitaires
make setup              # Initialiser le projet
make api-test           # Tester les endpoints
make clean              # Nettoyer les builds
```

Voir [Makefile](Makefile) pour toutes les commandes.

---

## 📂 Naviguer dans le Code Source

### Structure des Répertoires

```
src/main/java/com/carrentals/
├── CarRentalsApplication.java         ← Point d'entrée (à lire)
├── entities/
│   └── Car.java                       ← Modèle de données
├── repositories/
│   └── CarRepository.java             ← Accès BD
├── services/
│   └── CarService.java                ← Logique métier
└── controllers/
    └── CarController.java             ← Endpoints REST

src/main/resources/
├── application.properties              ← Configuration
└── data.sql                             ← Données de test

src/test/java/com/carrentals/
├── services/
│   └── CarServiceTest.java            ← Tests du service
├── controllers/
│   └── CarControllerTest.java         ← Tests du contrôleur
└── CarRentalsApplicationIntegrationTest.java  ← Tests E2E
```

---

## ❓ Questions Fréquentes

### Comment démarrer?
→ Lire [GETTING_STARTED.md](GETTING_STARTED.md)

### Comment utiliser Docker?
→ Lire [DOCKER_GUIDE.md](DOCKER_GUIDE.md)

### Comment faire les exercices?
→ Lire [EXERCISES.md](EXERCISES.md)

### Comment modifier le code?
→ Lire [CUSTOMIZATION.md](CUSTOMIZATION.md)

### Comment écrire du bon code?
→ Lire [BEST_PRACTICES.md](BEST_PRACTICES.md)

### Où trouver les API endpoints?
→ Lire [README.md](README.md) section "API Endpoints"

### Comment déboguer l'application?
→ Voir `.vscode/launch.json` ou lancer `./gradlew bootRun`

### Quel est le but de ce projet?
→ Lire [PROJECT_MANIFEST.md](PROJECT_MANIFEST.md)

---

## 📞 Support Ressources

### Ressources Officielles
- [Spring Boot Documentation](https://spring.io/projects/spring-boot)
- [Docker Documentation](https://docs.docker.com/)
- [Gradle Documentation](https://docs.gradle.org/)
- [Java 21 Documentation](https://docs.oracle.com/en/java/javase/21/)

### Concepts Clés à Comprendre
- **Spring Boot**: Framework Java pour créer des applications
- **REST API**: Architecture pour créer des services web
- **JPA**: Mapping objet-relationnel pour les BD
- **Docker**: Containerization pour le déploiement
- **Microservices**: Architecture distribuée

### Livres & Article Recommandés
- "Spring in Action" par Craig Walls
- "Docker for Developers" par Richard Blum
- "Building Microservices" par Sam Newman
- Articles: Maven Central Blog, Spring Blog

---

## 🎯 Roadmap d'Apprentissage Recommandée

```
Semaine 1         Semaine 2         Semaine 3         Semaine 4
Fondamentaux  →  REST & Spring  →  Docker     →  Projet Final
                                    
├─ Code Basics   ├─ Endpoints     ├─ Images       ├─ Custom Feature
├─ Architecture  ├─ Tests         ├─ Compose      ├─ Integration
└─ API Calls     └─ Validation    └─ Deployment   └─ Production Ready
```

---

## 📊 Checklist Progressive

### Phase 1: Setup (1 jour)
- [ ] Java 21 installé
- [ ] Projet cloné
- [ ] `make build` réussit
- [ ] `make run` fonctionne
- [ ] API endpoints testés

### Phase 2: Compréhension (3-4 jours)
- [ ] Code source compris
- [ ] Exercices Niveau 1 complétés
- [ ] Nouveaux endpoints créés
- [ ] Tests écrits et passent

### Phase 3: Docker (3-4 jours)
- [ ] Image Docker construite
- [ ] Conteneur fonctionne
- [ ] docker-compose déployé
- [ ] Optimisations appliquées

### Phase 4: Projet (4-5 jours)
- [ ] Fonctionnalité implémentée
- [ ] Tests écrits
- [ ] Documentation mise à jour
- [ ] Prêt pour présentation

---

## 🎓 Conseils pour l'Apprentissage

1. **Lisez d'abord la documentation** - Elle est là pour ça!
2. **Testez en console** - Utilisez curl ou Postman
3. **Écrivez du code** - La meilleure façon d'apprendre
4. **Lisez le code existant** - Comprenez les patterns utilisés
5. **Demandez l'aide** - Consultez les ressources ou instructeurs
6. **Pratiquez régulièrement** - 1-2h par jour > 8h une fois par semaine

---

## 🚀 Prêt à Commencer?

**Pour débuter maintenant:**

```bash
# 1. Naviguer au dossier
cd /Users/benoitcharroux/Desktop/microservices/DevOps

# 2. Lancer le setup
./setup.sh

# 3. Démarrer l'application
make run

# 4. Dans un autre terminal, tester
curl http://localhost:8080/api/cars
```

**Puis lire [GETTING_STARTED.md](GETTING_STARTED.md) pour les détails!**

---

## 📝 Notes

- Cette documentation est optimisée pour débuter rapidement
- Les fichiers sont organisés par cas d'usage
- Chaque document peut être lu indépendamment
- La progression logique est proposée mais flexible

**Bon apprentissage! 🎉**

---

*Créé pour le cours DevOps - Informatique | Mars 2026*
