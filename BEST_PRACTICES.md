# 🎯 Guide des Bonnes Pratiques DevOps

Ce guide définit les standards de développement et de déploiement pour le projet Car Rentals.

## 📋 Table des Matières

1. [Code Standards](#code-standards)
2. [Git Workflow](#git-workflow)
3. [Testing Standards](#testing-standards)
4. [Docker Best Practices](#docker-best-practices)
5. [Performance](#performance)
6. [Security](#security)
7. [Documentation](#documentation)

---

## 🔤 Code Standards

### Java Convention

```java
// ✅ BON
public class CarService {
    private static final Logger logger = LoggerFactory.getLogger(CarService.class);
    
    public List<Car> getCars() {
        logger.debug("Fetching all cars");
        return carRepository.findAll();
    }
}

// ❌ MAUVAIS
public class carservice { // toLowerCase
    public List getCars() { // No type
        System.out.println("Getting cars"); // Pour les logs
        return carRepository.findAll();
    }
}
```

### Naming Conventions

| Type | Convention | Exemple |
|------|-----------|---------|
| Classes | PascalCase | `CarService`, `CarRepository` |
| Methods | camelCase | `getCars()`, `rentCar()` |
| Constants | UPPER_SNAKE_CASE | `MAX_PRICE`, `DEFAULT_PORT` |
| Variables | camelCase | `carList`, `totalPrice` |
| Packages | lowercase.dot.separated | `com.carrentals.services` |

### File Organization

```
src/main/java/com/carrentals/
├── entities/          # JPA entities
├── repositories/      # Data access layer
├── services/          # Business logic
├── controllers/       # REST endpoints
├── exceptions/        # Custom exceptions
├── config/            # Configuration classes
└── utils/             # Utility classes
```

### Comments et Documentation

```java
/**
 * Retrieves all available cars for rent
 *
 * @return List of all cars
 * @throws DatabaseException if database access fails
 */
public List<Car> getCars() {
    // Implementation details
}

// AVOID: // TODO, // FIXME without context
// BETTER: // Refactor: Performance issue - need indexed query for large datasets
```

---

## 🌳 Git Workflow

### Branch Naming

```
feature/add-car-validation              # New feature
bugfix/fix-rental-availability         # Bug fix
hotfix/jwt-token-expiry                # Critical fix
docs/update-readme                      # Documentation
refactor/simplify-car-service          # Code refactoring
test/add-integration-tests              # Test improvements
```

### Commit Messages

```
✅ GOOD:
- "feat: Add car validation for price and plate number"
- "fix: Resolve database connection timeout issue"
- "docs: Update API endpoints documentation"
- "test: Add integration tests for rental scenario"

❌ BAD:
- "update code"
- "fix bug"
- "changes"
- "wip"
```

### Pull Request Checklist

- [ ] Code compiles without errors
- [ ] All tests pass (unit + integration)
- [ ] Code follows project conventions
- [ ] Documentation updated
- [ ] Commits have descriptive messages
- [ ] No sensitive data (passwords, keys) in code

---

## 🧪 Testing Standards

### Test Organization

```
src/test/java/com/carrentals/
├── services/
│   └── CarServiceTest.java           # Unit tests
├── controllers/
│   └── CarControllerTest.java        # Controller tests
└── CarRentalsApplicationIntegrationTest.java  # E2E tests
```

### Test Naming Convention

```java
// Method naming: test[MethodName]_[Condition]_[Expected]

// ✅ GOOD
@Test
void testGetCars_ReturnsAllCars() {}

@Test
void testRentCar_WithAvailableCar_MarkAsUnavailable() {}

@Test
void testRentCar_WithUnavailableCar_ThrowsException() {}

// ❌ BAD
@Test
void test1() {}

@Test
void testGetCars() {} // Ambiguous

@Test
void testRentCar() {} // What scenario?
```

### Test Coverage Goals

| Layer | Coverage Target |
|-------|-----------------|
| Services | 85%+ |
| Controllers | 75%+ |
| Repositories | 60%+ (usually mocked) |
| Entities | 50%+ |

### Writing Tests

```java
@SpringBootTest
class CarServiceTest {
    
    // Use Arrange-Act-Assert pattern
    @Test
    void testRentCar() {
        // ARRANGE: Setup test data
        Car car = new Car();
        car.setId(1L);
        car.setAvailable(true);
        
        // ACT: Perform the action
        Car result = carService.rentCar(1L);
        
        // ASSERT: Verify the result
        assertFalse(result.getAvailable());
    }
}
```

---

## 🐳 Docker Best Practices

### Dockerfile Optimization

```dockerfile
# ❌ MAUVAIS: Single stage, large image
FROM openjdk:21-jdk
WORKDIR /app
COPY . .
RUN ./gradlew build
EXPOSE 8080
ENTRYPOINT ["java", "-jar", "app.jar"]

# ✅ BON: Multi-stage, optimized size
FROM gradle:8.4-jdk21 as builder
WORKDIR /app
COPY gradle ./gradle
RUN ./gradlew dependencies  # Cache dependencies
COPY src ./src
RUN ./gradlew build

FROM openjdk:21-jdk-slim   # Smaller base image
COPY --from=builder /app/build/libs/*.jar app.jar
RUN useradd -m appuser
USER appuser
HEALTHCHECK --interval=30s CMD curl -f http://localhost:8080/api/cars
ENTRYPOINT ["java", "-jar", "app.jar"]
```

### Image Size Targets

| Stage | Target Size |
|-------|------------|
| Builder | < 500MB |
| Runtime | < 200MB |
| Optimized Alpine | < 150MB |

### Docker Compose Best Practices

```yaml
version: '3.8'

services:
  car-rentals:
    build:
      context: .
      dockerfile: Dockerfile
    container_name: car-rentals
    ports:
      - "8080:8080"
    environment:
      - SPRING_PROFILES_ACTIVE=docker
    healthcheck:
      test: ["CMD", "curl", "-f", "http://localhost:8080/api/cars"]
      interval: 30s
      timeout: 3s
      retries: 3
      start_period: 40s
    restart: unless-stopped
    networks:
      - app-network

networks:
  app-network:
    driver: bridge
```

---

## ⚡ Performance

### Database Optimization

```java
// ❌ MAUVAIS: N+1 Query Problem
List<Car> cars = carRepository.findAll();
for (Car car : cars) {
    // This triggers a new query for each car!
    List<Reservations> reservations = car.getReservations();
}

// ✅ BON: Eager Loading
@Query("SELECT c FROM Car c LEFT JOIN FETCH c.reservations")
List<Car> findAllWithReservations();
```

### Caching

```java
// ✅ Cache frequently accessed data
@Service
@EnableCaching
public class CarService {
    
    @Cacheable(value = "cars")
    public List<Car> getCars() {
        return carRepository.findAll();
    }
    
    @CacheEvict(value = "cars", allEntries = true)
    public Car rentCar(Long id) {
        // Logic...
    }
}
```

### JSON Serialization

```java
// ❌ MAUVAIS: Serialize everything
@Entity
public class Car {
    @OneToMany
    private List<Reservation> reservations;  // Causes circular references
}

// ✅ BON: Selective serialization
@Entity
public class Car {
    @OneToMany
    @JsonIgnore  // Don't serialize in REST responses
    private List<Reservation> reservations;
}
```

---

## 🔒 Security

### SQL Injection Prevention

```java
// ❌ MAUVAIS: Raw SQL
@Query("SELECT * FROM cars WHERE plate_number = '" + plateNumber + "'")
Car findByPlateNumber(String plateNumber);

// ✅ BON: Parameterized queries
@Query("SELECT c FROM Car c WHERE c.plateNumber = :plateNumber")
Car findByPlateNumber(@Param("plateNumber") String plateNumber);
```

### Input Validation

```java
// ✅ Use annotations et validation
@Entity
public class Car {
    @NotBlank(message = "Plate number is required")
    @Column(unique = true)
    private String plateNumber;
    
    @Positive(message = "Price must be positive")
    private Double price;
}

// In controller
@PostMapping
public ResponseEntity<Car> createCar(
    @Valid @RequestBody Car car) { // @Valid triggers validation
    // ...
}
```

### Password and Secrets

```
❌ NEVER commit:
- Passwords
- API Keys
- Database credentials
- Private keys
- AWS/Azure tokens

✅ USE:
- Environment variables
- .env files (in .gitignore)
- Secrets management (Vault, Azure Key Vault)
- Configuration servers
```

---

## 📖 Documentation

### README Section Checklist

- [ ] Project description
- [ ] Prerequisites
- [ ] Installation steps
- [ ] How to run
- [ ] API endpoints
- [ ] Database schema
- [ ] Troubleshooting
- [ ] Contributing guidelines

### Code Documentation

```java
/**
 * Rents a car to a customer (marks as unavailable)
 *
 * @param id the car ID to rent
 * @return the updated car with available=false
 * @throws IllegalArgumentException if car not found or already rented
 * 
 * @example
 *   GET /api/cars/1/rent
 *   Response: {"id": 1, "available": false}
 */
```

### API Documentation (Swagger/OpenAPI)

```java
@Operation(summary = "Rent a car", 
    description = "Marks a car as unavailable and rents it")
@ApiResponse(responseCode = "200", description = "Car rented successfully")
@ApiResponse(responseCode = "400", description = "Car already rented")
@ApiResponse(responseCode = "404", description = "Car not found")
@PostMapping("/{id}/rent")
public ResponseEntity<Car> rentCar(@PathVariable Long id) {
    // Implementation
}
```

---

## ✅ Pre-Commit Checklist

Avant de commit, vérifier:

```bash
# 1. Code style
./gradlew checkstyleMain

# 2. Run tests
./gradlew test

# 3. Build
./gradlew build

# 4. No secrets in code
git diff --cached | grep -iE "password|secret|key|token|api_key"

# 5. No debug code
git diff --cached | grep -E "System\.out|println|debugger|TODO|FIXME"

# 6. File permissions correct
git diff --cached --name-only --diff-filter=D

# 7. Commit message format
# Use: "type: Short description"
```

---

## 🎓 Code Review Checklist

Lorsque vous reviewez du code:

- [ ] Code solves the described problem
- [ ] Tests are included and passing
- [ ] No code duplication
- [ ] Performance impact considered
- [ ] Security considerations addressed
- [ ] Documentation is updated
- [ ] No debug code left
- [ ] Follows project conventions

---

## 🚀 Deployment Checklist

Avant de deployer en production:

- [ ] All tests passing
- [ ] Code reviewed and approved
- [ ] Security scanning passed
- [ ] Performance tested
- [ ] Backup created
- [ ] Rollback plan documented
- [ ] Monitoring configured
- [ ] Logs configured
- [ ] Database migrations tested
- [ ] Health checks working

---

## 📞 Questions & Support

Pour plus d'informations:
- Consultez Spring Boot docs
- Consultez les commentaires dans le code
- Demandez au lead développeur

Respecter ces standards garantit la qualité et la maintenabilité du projet! 🎉
