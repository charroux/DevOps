# Car Rentals Microservice

Un microservice Spring Boot simple pour la gestion de location de voitures - Projet éducatif DevOps.

## 📋 Caractéristiques

- **Framework**: Spring Boot 3.2.0
- **Langage**: Java 21
- **Build Tool**: Gradle
- **Database**: H2 (en mémoire)
- **Containerization**: Docker
- **Architecture**: REST API Microservice

## 📁 Structure du Projet

```
├── src/
│   ├── main/
│   │   ├── java/com/carrentals/
│   │   │   ├── CarRentalsApplication.java       # Classe principale
│   │   │   ├── entities/
│   │   │   │   └── Car.java                     # Entité JPA
│   │   │   ├── repositories/
│   │   │   │   └── CarRepository.java           # Repository Spring Data
│   │   │   ├── services/
│   │   │   │   └── CarService.java              # Logique métier
│   │   │   └── controllers/
│   │   │       └── CarController.java           # Endpoints REST
│   │   └── resources/
│   │       └── application.properties           # Configuration
├── Dockerfile                                   # Configuration Docker
├── docker-compose.yml                          # Orchestration Docker
├── build.gradle                                 # Configuration Gradle
└── README.md                                    # Ce fichier

```

## 🚀 Démarrage

### Prerequisites
- Java 21 JDK
- Docker (optionnel)
- Gradle (optionnel, utilise gradlew)

### Option 1: Exécution locale

```bash
# Compiler et lancer les tests
./gradlew build

# Lancer l'application
./gradlew bootRun
```

L'application sera disponible à `http://localhost:8080`

### Option 2: Avec Docker

```bash
# Builder et lancer avec docker-compose
docker-compose up --build

# Ou manuellement
docker build -t car-rentals .
docker run -p 8080:8080 car-rentals
```

## 📚 API Endpoints

### 1. Lister toutes les voitures
```bash
GET /api/cars
```

**Réponse:**
```json
[
  {
    "id": 1,
    "plateNumber": "ABC-123",
    "brand": "Tesla Model 3",
    "price": 45.50,
    "available": true
  }
]
```

### 2. Obtenir une voiture spécifique
```bash
GET /api/cars/{id}
```

**Exemple:**
```bash
GET /api/cars/1
```

**Réponse:**
```json
{
  "id": 1,
  "plateNumber": "ABC-123",
  "brand": "Tesla Model 3",
  "price": 45.50,
  "available": true
}
```

### 3. Louer une voiture
```bash
POST /api/cars/{id}/rent
```

**Exemple:**
```bash
POST /api/cars/1/rent
```

**Réponse (succès):**
```json
{
  "id": 1,
  "plateNumber": "ABC-123",
  "brand": "Tesla Model 3",
  "price": 45.50,
  "available": false
}
```

## 🗄️ Base de Données

Le projet utilise H2 (base de données en mémoire) pour la simplicité éducative.

- **URL Console H2**: `http://localhost:8080/h2-console`
- **JDBC URL**: `jdbc:h2:mem:testdb`
- **Username**: `sa`
- **Password**: (vide)

## 🏗️ Concepts DevOps Enseignés

### Containerization
- Construction d'une image Docker multi-stage
- Optimisation des couches Docker
- Exposition de ports

### Infrastructure as Code
- docker-compose pour l'orchestration
- Configuration externalisée (application.properties)

### Microservices
- Structure RESTful
- Séparation des couches (Controller, Service, Repository)
- Gestion des erreurs

### Java/Spring Boot
- Spring Data JPA pour la persistence
- Validation des données
- Dependency Injection
- Transaction Management

## 📝 Exemples de Testing

### Avec curl
```bash
# Ajouter une voiture (via bootstrap en BD)
curl -X GET http://localhost:8080/api/cars

# Louer une voiture
curl -X POST http://localhost:8080/api/cars/1/rent

# Vérifier son statut
curl -X GET http://localhost:8080/api/cars/1
```

### Avec Postman/Insomnia
1. Importer les endpoints (voir section API Endpoints)
2. Tester les différentes opérations

## 🔧 Configuration

### application.properties
- `server.port`: Port du serveur (défaut: 8080)
- `spring.jpa.hibernate.ddl-auto`: Stratégie de création de schéma (create-drop pour dev)
- `spring.h2.console.enabled`: Active la console H2

## 📦 Dépendances Principales

- `spring-boot-starter-web`: Support des APIs REST
- `spring-boot-starter-data-jpa`: Persist JPA
- `h2`: Base de données en mémoire
- `lombok`: Réduction du code boilerplate

## 🎓 Points d'apprentissage

1. **Spring Boot Fundamentals:**
   - Auto-configuration
   - Starter Dependencies
   - Embedded Tomcat

2. **REST API Design:**
   - HTTP Methods (GET, POST)
   - Status Codes
   - Resource Naming

3. **Database Access:**
   - JPA/Hibernate
   - Spring Data Repositories
   - Transaction Management

4. **Docker:**
   - Multi-stage builds
   - Image optimization
   - Container networking

## 📞 Support

Pour les questions ou problèmes, consultez la documentation Spring Boot:
- https://spring.io/projects/spring-boot
- https://docs.spring.io/spring-data/jpa/docs/current/reference/html/

## 📄 Licence

Projet éducatif - Libre d'utilisation
