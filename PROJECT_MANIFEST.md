# 📋 PROJECT_MANIFEST.md

## 🎯 Projet Car Rentals Microservice

Un projet Spring Boot complet pour enseigner les concepts DevOps aux étudiants en informatique.

### Version
- **Version**: 1.0.0
- **Date de Création**: Mars 2026
- **Dernière Mise à Jour**: Mars 2026
- **Statut**: Production Ready

---

## 📦 Dépendances Principales

| Composant | Version | Liaison |
|-----------|---------|---------|
| Spring Boot | 3.2.0 | [Website](https://spring.io/projects/spring-boot) |
| Java | 21 | [Website](https://www.oracle.com/java/) |
| Gradle | 8.4+ | [Website](https://gradle.org/) |
| H2 Database | Latest | [Website](http://www.h2database.com/) |
| Lombok | Latest | [Website](https://projectlombok.org/) |
| Docker | Latest | [Website](https://www.docker.com/) |

---

## 📁 Structure Complète du Projet

```
DevOps/
├── src/
│   ├── main/
│   │   ├── java/com/carrentals/
│   │   │   ├── CarRentalsApplication.java          # Point d'entrée
│   │   │   ├── entities/
│   │   │   │   └── Car.java                         # Entité JPA
│   │   │   ├── repositories/
│   │   │   │   └── CarRepository.java               # Accès BD
│   │   │   ├── services/
│   │   │   │   └── CarService.java                  # Logique métier
│   │   │   └── controllers/
│   │   │       └── CarController.java               # Endpoints REST
│   │   └── resources/
│   │       ├── application.properties               # Configuration
│   │       ├── application-docker.properties        # Config Docker
│   │       └── data.sql                              # Données initiales
│   └── test/
│       └── java/com/carrentals/
│           ├── services/
│           │   └── CarServiceTest.java              # Tests unitaires
│           ├── controllers/
│           │   └── CarControllerTest.java           # Tests contrôleur
│           └── CarRentalsApplicationIntegrationTest.java  # Tests E2E
├── .devcontainer/
│   └── devcontainer.json                            # Dev Container config
├── .vscode/
│   ├── settings.json                                # VS Code settings
│   ├── launch.json                                  # Debug config
│   └── extensions.json                              # Extensions recommandées
├── gradle/                                          # Gradle wrapper files
├── build.gradle                                     # Dépendances & config
├── settings.gradle                                  # Gradle settings
├── Dockerfile                                       # Image Docker simple
├── Dockerfile.optimized                             # Image optimisée
├── docker-compose.yml                               # Orchestration services
├── Makefile                                         # Commandes utiles
├── .gitignore                                       # Git exclusions
├── .dockerignore                                    # Docker build exclusions
├── setup.sh                                         # Script d'initialisation
├── README.md                                        # Documentation principale
├── GETTING_STARTED.md                               # Guide démarrage rapide
├── DOCKER_GUIDE.md                                  # Guide Docker détaillé
├── EXERCISES.md                                     # Exercices progressifs
├── CUSTOMIZATION.md                                 # Guide de customization
├── BEST_PRACTICES.md                                # Standards de code
└── PROJECT_MANIFEST.md                              # Ce fichier
```

---

## 🎓 Points d'Apprentissage par Fichier

### Code Source

| Fichier | Concepts Enseignés |
|---------|-------------------|
| `CarRentalsApplication.java` | Spring Boot bootstrap, auto-configuration |
| `Car.java` | JPA Entities, annotations, validation |
| `CarRepository.java` | Spring Data, repositories, queries |
| `CarService.java` | Business logic, @Service, dependency injection |
| `CarController.java` | REST controllers, @RequestMapping, HTTP methods |

### Configuration & DevOps

| Fichier | Concepts Enseignés |
|---------|-------------------|
| `application.properties` | Configuration externalizada, profils Spring |
| `Dockerfile` | Containerization, multi-stage builds |
| `docker-compose.yml` | Orchestration, networking, volumes |
| `Makefile` | Automation, scripts, best practices |

### Testing

| Fichier | Concepts Enseignés |
|---------|-------------------|
| `CarServiceTest.java` | Unit tests, mocking, assertions |
| `CarControllerTest.java` | Integration tests, MockMvc, REST testing |
| `CarRentalsApplicationIntegrationTest.java` | E2E tests, application context |

### Documentation

| Fichier | Contenu |
|---------|---------|
| `README.md` | Vue d'ensemble, API docs, concepts |
| `GETTING_STARTED.md` | Démarrage rapide (5 min) |
| `DOCKER_GUIDE.md` | Guide détaillé Docker avec phases |
| `EXERCISES.md` | Exercices progressifs (Niveau 1-5) |
| `CUSTOMIZATION.md` | Guide d'extension du projet |
| `BEST_PRACTICES.md` | Standards de code et conventions |

---

## 🔨 Outils & Commandes Essentiels

### Compilation & Tests

```bash
make build              # Compiler et tester
make test               # Exécuter les tests
./gradlew bootRun       # Lancer l'application
```

### Docker

```bash
make docker-build       # Construire l'image
make docker-run         # Lancer en conteneur
make compose-up         # Lancer avec docker-compose
make compose-down       # Arrêter les services
```

### Utilitaires

```bash
make help               # Afficher l'aide
make info               # Info du projet
make api-test           # Tester les endpoints
make setup              # Setup initial
```

---

## 📊 Statistiques du Projet

| Métrique | Valeur |
|----------|--------|
| Classes Java | 9 |
| Tests Unitaires | 12+ |
| Lignes de Code | ~500 |
| Fichiers de Documentation | 7 |
| Endpoints REST | 3 |
| Images Docker | 2 (standard + optimisée) |

---

## 🎯 Objectifs d'Apprentissage

### Semaine 1: Fondamentaux
✓ Comprendre l'architecture Spring Boot
✓ Créer des entités JPA
✓ Implémenter des repositories
✓ Créer des services métier

### Semaine 2: REST & Web
✓ Implémenter des endpoints REST
✓ Gérer les erreurs HTTP
✓ Écrire des tests unitaires
✓ Valider les données d'entrée

### Semaine 3: Containerization
✓ Comprendre Docker et conteneurs
✓ Écrire un Dockerfile
✓ Utiliser docker-compose
✓ Optimiser les images

### Semaine 4: Déploiement
✓ Déployer en production
✓ Implémenter des health checks
✓ Configurer le monitoring
✓ Gérer les logs

---

## 📋 Checklist d'Utilisation pour les Étudiants

### Installation
- [ ] Clone ou télécharge le projet
- [ ] Vérifie que Java 21 est installé
- [ ] Exécute `./setup.sh`
- [ ] Vérifie que `make build` fonctionne

### Apprentissage
- [ ] Lis `GETTING_STARTED.md`
- [ ] Lance l'application avec `make run`
- [ ] Teste les endpoints avec curl
- [ ] Explore le code source

### Exercices
- [ ] Complète les exercices Niveau 1-2
- [ ] Ajoute de nouveaux endpoints
- [ ] Écris des tests
- [ ] Dockerise l'application

### Projet Final
- [ ] Choisit une amélioration optionnelle
- [ ] Implmente la fonctionnalité
- [ ] Documente les changements
- [ ] Présente le résultat

---

## 🆘 Dépannage

### "Port 8080 déjà utilisé"
```bash
lsof -i :8080
kill -9 <PID>
```

### "Java non trouvé"
```bash
# macOS
/usr/libexec/java_home -v 21
brew install openjdk@21
```

### "Docker ne fonctionne pas"
```bash
docker ps
docker --version
docker run hello-world
```

---

## 📞 Support & Ressources

### Documentation Officielle
- [Spring Boot Docs](https://spring.io/projects/spring-boot)
- [Docker Docs](https://docs.docker.com/)
- [Gradle Docs](https://docs.gradle.org/)
- [Java 21 Docs](https://docs.oracle.com/en/java/javase/21/)

### Tutoriels Recommandés
1. Setting up a Spring Boot Project
2. Understanding Microservices Architecture
3. Docker for Developers
4. REST API Best Practices

### Support de l'Instructeur
- FAQ dans chaque fichier README
- Exercices avec solutions
- Exemples de code commentés

---

## 🔄 Flux de Mise à Jour

Pour les futures versions du projet:

```bash
# 1. Créer une branche
git checkout -b feature/nouvelle-feature

# 2. Apporter les changements
# ... modifier les fichiers ...

# 3. Tester
make test
make compose-up

# 4. Committer
git add .
git commit -m "feat: Description de la nouvelle feature"

# 5. Pusher
git push origin feature/nouvelle-feature

# 6. Créer une Pull Request
```

---

## 📄 Historique des Versions

### v1.0.0 (Mars 2026)
- ✅ Entité Car avec JPA
- ✅ Service avec 3 méthodes (getCars, getCar, rentCar)
- ✅ REST API avec 3 endpoints
- ✅ Dockerfile et docker-compose
- ✅ Tests unitaires et d'intégration
- ✅ Documentation complète
- ✅ Makefile avec commandes utiles
- ✅ Guides d'apprentissage progressifs

---

## 🎉 Conclusion

Ce projet fournit une base solide pour enseigner les concepts DevOps et microservices. Il est conçu pour être:

✅ **Éducatif**: Code clair et bien commenté
✅ **Progressif**: Exercices du niveau 1 au 5
✅ **Complet**: Documentation exhaustive
✅ **Extensible**: Facilement customisable
✅ **Production-Ready**: Bonnes pratiques incluses

Amusez-vous bien avec ce projet! 🚀

---

*Projet créé pour l'enseignement du DevOps - Classe CSI*
**Version 1.0.0 | Mars 2026**
