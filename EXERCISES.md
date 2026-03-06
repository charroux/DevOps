# Exercices et Améliorations pour Étudiants

Ce document propose des exercices progressifs et des améliorations que les étudiants peuvent réaliser.

## 📚 Exercices Progressifs

### Niveau 1: Compréhension du Code

**Exercice 1.1: Explorer la structure**
- [ ] Identifier tous les fichiers de configuration
- [ ] Mapper les dépendances entre les classes
- [ ] Expliquer le rôle de chaque couche (Entity, Repository, Service, Controller)

**Exercice 1.2: Modifier les entités**
- [ ] Ajouter le champ `color` à la classe `Car`
- [ ] Ajouter le champ `releaseYear` 
- [ ] Ajouter une validation pour l'année (entre 2000 et année courante)

**Exercice 1.3: Lire et comprendre les tests**
- [ ] Exécuter les tests unitaires
- [ ] Modifier un test pour vérifier le nouveau champ `color`
- [ ] Ajouter un nouveau test pour valider le champ `releaseYear`

---

### Niveau 2: Fonctionnalités Spring

**Exercice 2.1: Ajouter un endpoint pour créer une voiture**
```java
// Endpoint à implémenter
@PostMapping
public ResponseEntity<Car> createCar(@RequestBody Car car) {
    // À implémenter
}
```

**Exercice 2.2: Ajouter un endpoint pour retourner une voiture**
```java
// Endpoint à implémenter
@PostMapping("/{id}/return")
public ResponseEntity<Car> returnCar(@PathVariable Long id) {
    // À implémenter - remettre la voiture à disponible
}
```

**Exercice 2.3: Implementing Pagination**
```java
// Modifier la méthode getCars pour supporter la pagination
@GetMapping
public ResponseEntity<Page<Car>> getCars(
    @RequestParam(defaultValue = "0") int page,
    @RequestParam(defaultValue = "10") int size) {
    // À implémenter
}
```

**Exercice 2.4: Ajouter des filtres**
- [ ] Récupérer les voitures par marque
- [ ] Récupérer les voitures par gamme de prix
- [ ] Récupérer les voitures disponibles uniquement

---

### Niveau 3: Base de Données

**Exercice 3.1: Passer de H2 à PostgreSQL**
1. Ajouter la dépendance PostgreSQL à `build.gradle`
2. Modifier `application.properties` pour PostgreSQL
3. Lancer PostgreSQL en Docker
4. Mettre à jour `docker-compose.yml`

**Exercice 3.2: Ajouter une entité Reservation**
```java
@Entity
public class Reservation {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @ManyToOne
    private Car car;
    
    private LocalDateTime rentalDate;
    private LocalDateTime returnDate;
    private String customerName;
}
```

**Exercice 3.3: Relationship Mapping**
- [ ] Créer une relation One-to-Many (Car -> Reservations)
- [ ] Implémenter des requêtes pour trouver les réservations d'une voiture
- [ ] Calculer le chiffre d'affaires par voiture

---

### Niveau 4: Docker et Déploiement

**Exercice 4.1: Optimiser le Dockerfile**
- [ ] Utiliser Alpine au lieu de slim
- [ ] Implémenter un vrai multi-stage build
- [ ] Réduire la taille de l'image sous 200MB

**Exercice 4.2: Docker Compose Avancé**
- [ ] Ajouter PostgreSQL au docker-compose
- [ ] Ajouter un service PgAdmin pour gérer la BD
- [ ] Configurer les health checks
- [ ] Ajouter des variables d'environnement

**Exercice 4.3: Networking Docker**
- [ ] Créer un réseau personnalisé
- [ ] Connecter plusieurs conteneurs
- [ ] Tester la communication inter-conteneurs

---

### Niveau 5: Amélioration et Maintenance

**Exercice 5.1: Ajouter du Logging**
```java
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

// À ajouter dans le Service
private static final Logger logger = LoggerFactory.getLogger(CarService.class);
```

**Exercice 5.2: Gestion des Erreurs Globales**
```java
@RestControllerAdvice
public class GlobalExceptionHandler {
    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<?> handleIllegalArgument(IllegalArgumentException e) {
        // À implémenter
    }
}
```

**Exercice 5.3: Ajouter Actuator Spring Boot**
```gradle
implementation 'org.springframework.boot:spring-boot-starter-actuator'
```

Endpoints fournis:
- `/actuator/health` - État de l'application
- `/actuator/metrics` - Métriques
- `/actuator/metrics/jvm.memory.used` - Mémoire utilisée

---

## 🎯 Projets d'Amélioration

### Projet A: Système de Tarification Dynamique

**Objectif:** Implémenter un système où le prix change selon la demande

```java
@Service
public class PricingService {
    // Calcul du prix basé sur:
    // - La marque
    // - L'année de la voiture
    // - La demande actuelle
    public Double calculatePrice(Car car) {
        // À implémenter
    }
}
```

**Points d'apprentissage:**
- Refactoring du code existant
- Logique métier complexe
- Testing des services

---

### Projet B: Système d'Authentification

**Objectif:** Ajouter Spring Security

```gradle
implementation 'org.springframework.boot:spring-boot-starter-security'
```

**Features:**
- [ ] Authentification utilisateur (JWT)
- [ ] Roles (ADMIN, USER)
- [ ] Restreindre certains endpoints (création, suppression)
- [ ] Audit des locations

---

### Projet C: Documentation API avec Swagger/Springdoc

**Objectif:** Générer une documentation interactive

```gradle
implementation 'org.springdoc:springdoc-openapi-starter-webmvc-ui:2.0.0'
```

**À faire:**
- [ ] Ajouter des annotations `@Operation`, `@Parameter`
- [ ] Documenter tous les endpoints
- [ ] Générer et tester la Swagger UI
- [ ] Exporter en Postman

---

### Projet D: Cache et Performance

**Objectif:** Optimiser les requêtes

```gradle
implementation 'org.springframework.boot:spring-boot-starter-cache'
```

**À implémenter:**
- [ ] Cache des voitures disponibles
- [ ] Invalidation du cache lors de location
- [ ] Monitoring du cache
- [ ] Tests de performance

---

### Projet E: Microservices Avancé

**Objectif:** Ajouter plusieurs microservices

```
├── car-service/          # Service voitures
├── rental-service/       # Service location
├── invoice-service/      # Service facturation
└── docker-compose.yml    # Orchestrer tous les services
```

**Concepts:**
- Service-to-service communication (HTTP/REST)
- Gestion distribuée des transactions
- Service discovery

---

## 🔬 Cas de Test Avancé

### Test 1: Scénario de Location Complète

```bash
# 1. Récupérer tous les véhicules disponibles
GET /api/cars

# 2. Louer la première voiture
POST /api/cars/1/rent

# 3. Vérifier qu'elle n'est plus disponible
GET /api/cars/1
# Devrait retourner available: false

# 4. Essayer de la louer à nouveau
POST /api/cars/1/rent
# Devrait échouer avec erreur

# 5. Retourner la voiture
POST /api/cars/1/return

# 6. Vérifier qu'elle est à nouveau disponible
GET /api/cars/1
# Devrait retourner available: true
```

### Test 2: Load Testing

```bash
# Installer Apache Bench
# macOS
brew install httpd

# Générer 1000 requêtes, 100 en parallèle
ab -n 1000 -c 100 http://localhost:8080/api/cars
```

### Test 3: Test Docker

```bash
# Vérifier que l'application démarre correctement en Docker
docker run -p 8080:8080 car-rentals:1.0.0

# Attendre 10 secondes
sleep 10

# Tester l'endpoint
curl http://localhost:8080/api/cars

# Résultat: 200 OK avec liste de voitures
```

---

## 📈 Progression Recommandée

### Semaine 1: Fondamentaux
- [ ] Exercices 1.1 à 1.3
- [ ] Construire et lancer localement
- [ ] Lire toute la documentation

### Semaine 2: Spring Boot
- [ ] Exercices 2.1 à 2.4
- [ ] Ajouter les nouveaux endpoints
- [ ] Écrire les tests correspondants

### Semaine 3: Docker
- [ ] Exercices 4.1 à 4.3
- [ ] Optimizer le Dockerfile
- [ ] Multi-service docker-compose

### Semaine 4: Projets
- [ ] Choisir un projet (A, B, C, D ou E)
- [ ] Implémenter les features
- [ ] Présenter le résultat

---

## 🎓 Ressources d'Apprentissage

### Documentation Officielle
- [Spring Boot Docs](https://spring.io/projects/spring-boot)
- [Spring Data JPA](https://spring.io/projects/spring-data-jpa)
- [Docker Documentation](https://docs.docker.com/)

### Tutoriels Recommandés
- Spring Boot REST API
- Docker pour les développeurs
- Microservices avec Spring Boot

### LiveCoding Suggestions
- [ ] Session 1: Setup du project + premiers endpoints
- [ ] Session 2: Spring Data JPA et repository patterns
- [ ] Session 3: Dockerisation et docker-compose
- [ ] Session 4: Debugging Docker containers

---

## ❓ Questions de Réflexion

1. Pourquoi utiliser une couche Service entre Repository et Controller?
2. Quel est l'avantage d'un multi-stage Dockerfile?
3. Comment garantir la cohérence des données avec une BD distribuée?
4. Comment scaler horizontalement une application Docker?
5. Quels sont les avantages/inconvénients des microservices?

---

## 📝 Grille d'Évaluation

| Critère | Points | Notes |
|---------|--------|-------|
| Code fonctionne | 30 | |
| Tests (unitaires + intégration) | 20 | |
| Documentation | 15 | |
| Docker + déploiement | 20 | |
| Bonus (features additionnelles) | 15 | |
| **Total** | **100** | |

---

Bon apprentissage! 🚀
