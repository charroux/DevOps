# 🚀 Getting Started - Guide de Démarrage Rapide

Bienvenue dans le projet microservice **Car Rentals**! Ce guide vous permettra de démarrer en 5 minutes.

## ⚡ Démarrage Ultra-Rapide (5 min)

### 1️⃣ Vérifier les prérequis

```bash
# Vérifier Java
java -version

# Vous devriez voir:
# openjdk version "21" 2023-09-19 LTS
```

### 2️⃣ Construire le projet

```bash
# Depuis la racine du projet
cd /Users/benoitcharroux/Desktop/microservices/DevOps

# Compiler
./gradlew clean build
```

### 3️⃣ Lancer l'application

```bash
./gradlew bootRun

# Vous verrez:
# Started CarRentalsApplication in X.XXX seconds
```

### 4️⃣ Tester l'API

Ouvrez un autre terminal:

```bash
# Récupérer toutes les voitures
curl http://localhost:8080/api/cars

# Vous verrez la liste des voitures en JSON
```

✅ **Félicitations! L'application fonctionne!**

---

## 📚 Structure du Projet Expliquée

```
DevOps/
├── src/
│   ├── main/
│   │   ├── java/com/carrentals/
│   │   │   ├── CarRentalsApplication.java    ← Point d'entrée
│   │   │   ├── entities/
│   │   │   │   └── Car.java                  ← Données (BD)
│   │   │   ├── repositories/
│   │   │   │   └── CarRepository.java        ← Accès BD
│   │   │   ├── services/
│   │   │   │   └── CarService.java           ← Logique métier
│   │   │   └── controllers/
│   │   │       └── CarController.java        ← Endpoints HTTP
│   │   └── resources/
│   │       ├── application.properties        ← Configuration
│   │       └── data.sql                      ← Données initiales
│   └── test/                                 ← Tests unitaires
├── Dockerfile                                 ← Docker
├── docker-compose.yml                        ← Docker Compose
├── build.gradle                              ← Dépendances
├── Makefile                                  ← Commandes utiles
└── README.md                                 ← Documentation

```

---

## 🎯 Concepts Clés à Comprendre

### 1. **Architecture en Couches**

```
┌──────────────────────────────┐
│  Controller (REST API)       │  Reçoit les requêtes HTTP
├──────────────────────────────┤
│  Service (Logique métier)    │  Traite la logique
├──────────────────────────────┤
│  Repository (Accès BD)       │  Récupère les données
├──────────────────────────────┤
│  Entity (Modèle de données)  │  Représente les données
└──────────────────────────────┘
```

**Exemple:** `GET /api/cars`
1. Le **Controller** reçoit la requête
2. Il appelle le **Service**
3. Le **Service** demande au **Repository**
4. Le **Repository** accède à l'**Entity** en BD

### 2. **Spring Boot Annotations**

```java
@Entity              // Classe = Table en BD
@Repository          // Classe = Accès aux données
@Service             // Classe = Logique métier
@RestController      // Classe = Endpoints HTTP
@Autowired          // Injection de dépendances
@RequestMapping     // URL de base
@GetMapping         // GET HTTP
@PostMapping        // POST HTTP
```

### 3. **REST API Conventions**

| Méthode | URL | Action |
|---------|-----|--------|
| GET | `/api/cars` | Récupérer toutes |
| GET | `/api/cars/1` | Récupérer une |
| POST | `/api/cars` | Créer une nouvelle |
| POST | `/api/cars/1/rent` | Louer la voiture 1 |

---

## 🔧 Commandes les Plus Utiles

```bash
# 🏗️ Compiler le projet
make build

# 🚀 Lancer l'application
make run

# 🧪 Lancer les tests
make test

# 🐳 Lancer avec Docker
make docker-build
make docker-run

# 🔧 Utiliser docker-compose (plus facile)
make compose-up

# 📋 Voir tous les commandes
make help
```

---

## 📋 Premier Exercice: Tester l'API

### Etape 1: Lancer l'application
```bash
make run
```

### Etape 2: Ouvrir un autre terminal

```bash
# Récupérer toutes les voitures
curl -s http://localhost:8080/api/cars | python3 -m json.tool

# Résultat: Une liste de 8 voitures avec id, plateNumber, brand, price, available
```

### Etape 3: Louer une voiture

```bash
# Louer la voiture avec ID 1
curl -X POST http://localhost:8080/api/cars/1/rent

# Vérifier qu'elle n'est plus disponible
curl http://localhost:8080/api/cars/1 | python3 -m json.tool

# Vous verrez: "available": false
```

### Etape 4: Voir la BD en graphique

Ouvrez votre navigateur:
```
http://localhost:8080/h2-console
```

Connectez-vous avec:
- JDBC URL: `jdbc:h2:mem:testdb`
- Username: `sa`
- Password: (laisser vide)

Puis exécutez:
```sql
SELECT * FROM cars;
```

✅ Vous verrez la voiture 1 avec `available = false`

---

## 🐳 Lancer avec Docker (Bonus)

C'est beaucoup plus simple!

```bash
# Une seule commande
make compose-up

# C'est prêt!
curl http://localhost:8080/api/cars

# Arrêter
make compose-down
```

**C'est quoi Docker?**
- Un conteneur = Une "boîte" isolée avec l'application
- Garantit que ça fonctionne partout (même configuration)
- Utile pour déployer en production

---

## 🆘 Troubleshooting

### ❌ "Le port 8080 est déjà utilisé"
```bash
# Vérifier quel processus utilise le port
lsof -i :8080

# Arrêter le processus
kill -9 <PID>

# Ou utiliser un autre port
./gradlew bootRun --args='--server.port=8081'
```

### ❌ "Gradle not found"
```bash
# S'assurer qu'on est dans le bon dossier
cd /Users/benoitcharroux/Desktop/microservices/DevOps

# Rendre executable
chmod +x gradlew

# Essayer à nouveau
./gradlew --version
```

### ❌ "Java 21 non installé"
```bash
# Installer Java 21 avec Homebrew
brew install openjdk@21

# Vérifier
java -version
```

### ❌ "Les tests échouent"
```bash
# Lancer les tests en verbose
make test

# Voir les détails
./gradlew test --info
```

---

## 📖 Fichiers à Lire en Priorité

1. **[README.md](README.md)** - Vue d'ensemble complète
2. **[DOCKER_GUIDE.md](DOCKER_GUIDE.md)** - Guide Docker détaillé
3. **[EXERCISES.md](EXERCISES.md)** - Exercices progressifs
4. **Code source:**
   - [Car.java](src/main/java/com/carrentals/entities/Car.java) - Entité
   - [CarService.java](src/main/java/com/carrentals/services/CarService.java) - Service
   - [CarController.java](src/main/java/com/carrentals/controllers/CarController.java) - API

---

## 🎓 Prochaines Étapes

### Semaine 1: Comprendre le code
- [ ] Lire le README
- [ ] Lancer l'application
- [ ] Tester l'API avec curl
- [ ] Explorer la structure du code
- [ ] Faire les exercices niveau 1

### Semaine 2: Modifier le code
- [ ] Ajouter un nouveau champ à Car (color, année)
- [ ] Créer un nouvel endpoint
- [ ] Écrire des tests
- [ ] Faire les exercices niveau 2

### Semaine 3: Docker
- [ ] Construire l'image Docker
- [ ] Lancer en Docker
- [ ] Utiliser docker-compose
- [ ] Optimiser le Dockerfile
- [ ] Faire les exercices niveau 4

### Semaine 4: Projet Final
- [ ] Choisir un projet (PostgreSQL, Security, Swagger, etc.)
- [ ] Implémenter les nouvelles features
- [ ] Présenter à la classe

---

## 📊 Checklist d'Installation

- [ ] Java 21 installé
- [ ] Projet cloné/téléchargé
- [ ] `./gradlew build` fonctionne
- [ ] `./gradlew bootRun` lance l'app
- [ ] Les tests passent (`make test`)
- [ ] L'API répond (`curl http://localhost:8080/api/cars`)
- [ ] Docker installé (optionnel)
- [ ] `make compose-up` fonctionne (avec Docker)

---

## 🤔 Questions Fréquentes

**Q: Comment modifier le port 8080?**
A: Éditer `src/main/resources/application.properties` et changer `server.port=8080`

**Q: Où sont stockées les données?**
A: En mémoire dans H2. Elles disparaissent au redémarrage (c'est normal pour le dev)

**Q: Comment ajouter une nouvelle voiture?**
A: Éditer `src/main/resources/data.sql` et ajouter une ligne INSERT

**Q: Comment changer de base données?**
A: Voir le guide Docker ou les exercices

**Q: Est-ce que l'app fonctionne avec PostgreSQL?**
A: Oui! C'est un exercice dans EXERCISES.md

---

## 🆘 Besoin d'Aide?

1. Consultez le **[README.md](README.md)** - La doc complète
2. Consultez le **[DOCKER_GUIDE.md](DOCKER_GUIDE.md)** - Pour Docker
3. Consultez le **[EXERCISES.md](EXERCISES.md)** - Pour les solutions
4. Consultez les commentaires dans le code source
5. Consultez la [documentation Spring Boot](https://spring.io/projects/spring-boot)

---

## 🎉 C'est Prêt!

Vous avez maintenant une application microservice fonctionnelle avec:
- ✅ Spring Boot
- ✅ REST API
- ✅ Base de données H2
- ✅ Docker
- ✅ Tests unitaires

Amusez-vous bien avec ce projet DevOps! 🚀

```
╔════════════════════════════════════════════════════════════╗
║                                                            ║
║   Démarrez avec:   make run                               ║
║   Ou avec Docker:  make compose-up                        ║
║                                                            ║
║   Bonne chance! 🚀                                         ║
║                                                            ║
╚════════════════════════════════════════════════════════════╝
```
