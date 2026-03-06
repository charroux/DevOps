# 🔧 Customization Guide

Ce guide explique comment personnaliser et étendre le projet Car Rentals pour vos besoins spécifiques.

## 📝 Table des Matières

1. [Ajouter des Champs à Car](#ajouter-des-champs-à-car)
2. [Créer une Nouvelle Entité](#créer-une-nouvelle-entité)
3. [Ajouter des Endpoints](#ajouter-des-endpoints)
4. [Changer la Base de Données](#changer-la-base-de-données)
5. [Configurer la Sécurité](#configurer-la-sécurité)
6. [Monitorer l'Application](#monitorer-lapplication)

---

## 📝 Ajouter des Champs à Car

### Étape 1: Modifier l'Entité Car

Ouvrir `src/main/java/com/carrentals/entities/Car.java`

```java
@Entity
@Table(name = "cars")
public class Car {
    // Champs existants...
    
    // AJOUTER:
    @Column(nullable = true)
    private String color;
    
    @Column(nullable = true)
    @Min(value = 1900, message = "Year must be >= 1900")
    @Max(value = 2100, message = "Year must be <= 2100")
    private Integer releaseYear;
    
    @Column(nullable = false)
    @Enumerated(EnumType.STRING)
    private CarType carType = CarType.SEDAN;
    
    // Getters et Setters (générer avec Lombok ou IDE)
    // Le Lombok @Data génère automatiquement getters/setters
}
```

### Étape 2: Créer un Enum CarType

Créer `src/main/java/com/carrentals/entities/CarType.java`

```java
public enum CarType {
    SEDAN,
    SUV,
    COUPE,
    TRUCK,
    VAN,
    ELECTRIC,
    HYBRID
}
```

### Étape 3: Mettre à Jour les Données Initiales

Modifier `src/main/resources/data.sql`

```sql
INSERT INTO cars (plate_number, brand, price, available, color, release_year, car_type) VALUES
('ABC-001', 'Tesla Model 3', 45.50, true, 'White', 2023, 'ELECTRIC'),
('DEF-002', 'BMW i4', 60.00, true, 'Black', 2022, 'ELECTRIC'),
-- ...
```

### Étape 4: Créer une Migration

Créer `src/main/resources/schema.sql` pour les modifications de schéma

```sql
ALTER TABLE cars ADD COLUMN color VARCHAR(50);
ALTER TABLE cars ADD COLUMN release_year INT;
ALTER TABLE cars ADD COLUMN car_type VARCHAR(50) DEFAULT 'SEDAN';
```

### Étape 5: Tester

```bash
./gradlew bootRun

# Tester l'endpoint
curl http://localhost:8080/api/cars/1 | python3 -m json.tool
```

---

## 🏗️ Créer une Nouvelle Entité

Exemple: Créer une entité `Reservation`

### Étape 1: Créer l'Entité

Créer `src/main/java/com/carrentals/entities/Reservation.java`

```java
@Entity
@Table(name = "reservations")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Reservation {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "car_id", nullable = false)
    private Car car;

    @Column(nullable = false)
    private String customerName;

    @Column(nullable = false)
    private LocalDateTime rentalDate;

    @Column(nullable = false)
    private LocalDateTime returnDate;

    @Column(nullable = false)
    private Double totalPrice;

    @Enumerated(EnumType.STRING)
    private ReservationStatus status = ReservationStatus.ACTIVE;
}
```

### Étape 2: Créer le Repository

Créer `src/main/java/com/carrentals/repositories/ReservationRepository.java`

```java
@Repository
public interface ReservationRepository extends JpaRepository<Reservation, Long> {
    List<Reservation> findByCar(Car car);
    List<Reservation> findByCustomerName(String customerName);
    List<Reservation> findByStatus(ReservationStatus status);
}
```

### Étape 3: Créer le Service

Créer `src/main/java/com/carrentals/services/ReservationService.java`

```java
@Service
@RequiredArgsConstructor
public class ReservationService {

    private final ReservationRepository reservationRepository;
    private final CarRepository carRepository;

    public Reservation createReservation(Long carId, String customerName, 
                                       LocalDateTime rentalDate, 
                                       LocalDateTime returnDate) {
        Car car = carRepository.findById(carId)
            .orElseThrow(() -> new IllegalArgumentException("Car not found"));

        Reservation reservation = new Reservation();
        reservation.setCar(car);
        reservation.setCustomerName(customerName);
        reservation.setRentalDate(rentalDate);
        reservation.setReturnDate(returnDate);
        reservation.setTotalPrice(calculatePrice(car, rentalDate, returnDate));

        return reservationRepository.save(reservation);
    }

    private Double calculatePrice(Car car, LocalDateTime start, LocalDateTime end) {
        long days = ChronoUnit.DAYS.between(start, end);
        return car.getPrice() * days;
    }
}
```

### Étape 4: Créer le Controller

Créer `src/main/java/com/carrentals/controllers/ReservationController.java`

```java
@RestController
@RequestMapping("/api/reservations")
@RequiredArgsConstructor
public class ReservationController {

    private final ReservationService reservationService;

    @PostMapping
    public ResponseEntity<Reservation> createReservation(
        @RequestParam Long carId,
        @RequestParam String customerName,
        @RequestParam LocalDateTime rentalDate,
        @RequestParam LocalDateTime returnDate) {
        
        Reservation reservation = reservationService.createReservation(
            carId, customerName, rentalDate, returnDate);
        return ResponseEntity.status(HttpStatus.CREATED).body(reservation);
    }
}
```

---

## 🔌 Ajouter des Endpoints

### Exemple: Ajouter filtrage par marque

Modifier `CarRepository.java`

```java
public interface CarRepository extends JpaRepository<Car, Long> {
    List<Car> findByBrand(String brand);
    List<Car> findByBrandAndAvailableTrue(String brand);
    List<Car> findByPriceBetween(Double minPrice, Double maxPrice);
}
```

Modifier `CarController.java`

```java
@GetMapping
public ResponseEntity<List<Car>> getCars(
    @RequestParam(required = false) String brand,
    @RequestParam(required = false) Double minPrice,
    @RequestParam(required = false) Double maxPrice) {
    
    if (brand != null) {
        return ResponseEntity.ok(carService.getCarsByBrand(brand));
    }
    
    if (minPrice != null && maxPrice != null) {
        return ResponseEntity.ok(carService.getCarsByPriceRange(minPrice, maxPrice));
    }
    
    return ResponseEntity.ok(carService.getCars());
}
```

Test:

```bash
# Récupérer les voitures Tesla
curl "http://localhost:8080/api/cars?brand=Tesla"

# Récupérer les voitures entre 40 et 60
curl "http://localhost:8080/api/cars?minPrice=40&maxPrice=60"
```

---

## 🔄 Changer la Base de Données

### De H2 à PostgreSQL

#### Étape 1: Ajouter la dépendance PostgreSQL

Modifier `build.gradle`

```gradle
dependencies {
    // Remplacer H2:
    // runtimeOnly 'com.h2database:h2'
    
    // Par PostgreSQL:
    runtimeOnly 'org.postgresql:postgresql'
}
```

#### Étape 2: Configurer la Connexion

Modifier `src/main/resources/application.properties`

```properties
# PostgreSQL Configuration
spring.datasource.url=jdbc:postgresql://localhost:5432/car_rentals
spring.datasource.username=postgres
spring.datasource.password=postgres
spring.datasource.driver-class-name=org.postgresql.Driver

# JPA/Hibernate
spring.jpa.database-platform=org.hibernate.dialect.PostgreSQLDialect
spring.jpa.hibernate.ddl-auto=update
```

#### Étape 3: Lancer PostgreSQL avec Docker

Ajouter à `docker-compose.yml`

```yaml
version: '3.8'

services:
  postgres:
    image: postgres:15-alpine
    container_name: postgres-db
    environment:
      POSTGRES_DB: car_rentals
      POSTGRES_USER: postgres
      POSTGRES_PASSWORD: postgres
    ports:
      - "5432:5432"
    volumes:
      - postgres_data:/var/lib/postgresql/data
    networks:
      - app-network

  car-rentals:
    build: .
    ports:
      - "8080:8080"
    depends_on:
      - postgres
    environment:
      SPRING_DATASOURCE_URL: jdbc:postgresql://postgres:5432/car_rentals
      SPRING_DATASOURCE_USERNAME: postgres
      SPRING_DATASOURCE_PASSWORD: postgres
    networks:
      - app-network

volumes:
  postgres_data:

networks:
  app-network:
```

#### Étape 4: Lancer

```bash
docker-compose up -d

# Attendre que PostgreSQL démarre
sleep 10

./gradlew bootRun
```

---

## 🔐 Configurer la Sécurité

### Ajouter Spring Security

#### Étape 1: Dépendances

```gradle
implementation 'org.springframework.boot:spring-boot-starter-security'
implementation 'io.jsonwebtoken:jjwt-api:0.12.5'
runtimeOnly 'io.jsonwebtoken:jjwt-impl:0.12.5'
runtimeOnly 'io.jsonwebtoken:jjwt-jackson:0.12.5'
```

#### Étape 2: Configuration

Créer `src/main/java/com/carrentals/config/SecurityConfig.java`

```java
@Configuration
@EnableWebSecurity
public class SecurityConfig {

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http
            .authorizeHttpRequests(auth -> auth
                .requestMatchers("/api/cars/**").authenticated()
                .requestMatchers("/api/public/**").permitAll()
                .anyRequest().authenticated()
            )
            .httpBasic(Customizer.withDefaults());
        
        return http.build();
    }

    @Bean
    public UserDetailsService userDetailsService() {
        return new InMemoryUserDetailsManager(
            User.withDefaultPasswordEncoder()
                .username("admin")
                .password("admin")
                .roles("ADMIN")
                .build()
        );
    }
}
```

---

## 📊 Monitorer l'Application

### Ajouter Spring Boot Actuator

#### Étape 1: Dépendance

```gradle
implementation 'org.springframework.boot:spring-boot-starter-actuator'
```

#### Étape 2: Configuration

```properties
# application.properties
management.endpoints.web.exposure.include=health,metrics,info
management.endpoint.health.show-details=always
```

#### Étape 3: Accéder aux métriques

```bash
# Health check
curl http://localhost:8080/actuator/health

# Métriques
curl http://localhost:8080/actuator/metrics

# Mémoire JVM
curl http://localhost:8080/actuator/metrics/jvm.memory.used
```

---

## 📚 Ressources

- [Spring Boot Documentation](https://spring.io/projects/spring-boot)
- [Spring Data JPA](https://spring.io/projects/spring-data-jpa)
- [Spring Security](https://spring.io/projects/spring-security)
- [PostgreSQL JDBC](https://jdbc.postgresql.org/)

Bon développement! 🎉
