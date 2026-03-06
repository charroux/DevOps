# Guide DevOps - Construire et Déployer avec Docker

Ce guide explique comment les étudiants peuvent construire, tester et déployer l'application microservice avec Docker.

## 📋 Prérequis

- Docker installé et en cours d'exécution ([Installation](https://docs.docker.com/get-docker/))
- Docker Compose ([Installation](https://docs.docker.com/compose/install/))
- Git (optionnel, pour cloner le repo)

## 🏗️ Phase 1: Construction Locale

### Étape 1.1: Compiler le projet

```bash
cd /path/to/DevOps
./gradlew clean build
```

**Points clés:**
- `clean`: Supprime les builds précédents
- `build`: Compile le code, exécute les tests, crée le JAR
- Le JAR est généré dans `build/libs/car-rentals-1.0.0.jar`

### Étape 1.2: Lancer localement

```bash
./gradlew bootRun
```

Accédez à:
- Application: http://localhost:8080/api/cars
- Console H2: http://localhost:8080/h2-console

## 🐳 Phase 2: Containerization

### Étape 2.1: Comprendre le Dockerfile

```dockerfile
# Stage 1: Builder
FROM openjdk:21-jdk-slim as builder
WORKDIR /app
COPY . .
RUN ./gradlew clean build -x test

# Stage 2: Runtime
FROM openjdk:21-jdk-slim
WORKDIR /app
COPY --from=builder /app/build/libs/*.jar app.jar
EXPOSE 8080
ENTRYPOINT ["java", "-jar", "app.jar"]
```

**Concepts enseignés:**
- **Multi-stage builds**: Réduit la taille de l'image finale
- **Layers**: Chaque commande crée une couche
- **Base image**: `openjdk:21-jdk-slim` (compact)

### Étape 2.2: Construire l'image Docker

```bash
# Construction manuelle
docker build -t car-rentals:1.0.0 .

# Vérifier l'image
docker images | grep car-rentals
```

### Étape 2.3: Exécuter le conteneur

```bash
# Lancer le conteneur
docker run -p 8080:8080 --name car-rentals-container car-rentals:1.0.0

# Tester
curl http://localhost:8080/api/cars

# Arrêter le conteneur
docker stop car-rentals-container

# Supprimer le conteneur
docker rm car-rentals-container
```

### Étape 2.4: Debugger le conteneur

```bash
# Voir les logs
docker logs car-rentals-container

# Logs en temps réel
docker logs -f car-rentals-container

# Accéder au shell du conteneur
docker exec -it car-rentals-container /bin/bash
```

## 📦 Phase 3: Docker Compose

### Étape 3.1: Comprendre docker-compose.yml

```yaml
version: '3.8'

services:
  car-rentals:
    build:
      context: .
      dockerfile: Dockerfile
    ports:
      - "8080:8080"
    environment:
      - SPRING_DATASOURCE_URL=jdbc:h2:mem:testdb
    container_name: car-rentals-service
```

**Concepts:**
- **services**: Définit les conteneurs à exécuter
- **build**: Construit l'image à partir du Dockerfile
- **ports**: Expose le port 8080
- **environment**: Variables d'environnement

### Étape 3.2: Lancer avec Docker Compose

```bash
# Construire et lancer
docker-compose up --build

# Lancer en arrière-plan
docker-compose up -d

# Voir les logs
docker-compose logs -f

# Arrêter
docker-compose down
```

## 🧪 Phase 4: Test et Validation

### Étape 4.1: Tester l'API

```bash
# Récupérer toutes les voitures
curl -X GET http://localhost:8080/api/cars

# Récupérer une voiture spécifique
curl -X GET http://localhost:8080/api/cars/1

# Louer une voiture
curl -X POST http://localhost:8080/api/cars/1/rent

# Vérifier que la voiture n'est plus disponible
curl -X GET http://localhost:8080/api/cars/1
```

### Étape 4.2: Accéder à la console H2

```
URL: http://localhost:8080/h2-console
JDBC URL: jdbc:h2:mem:testdb
Username: sa
Password: (vide)
```

### Étape 4.3: Exécuter les tests unitaires

```bash
./gradlew test

# Voir les résultats en détail
./gradlew test --info
```

## 🚀 Phase 5: Optimisations et Bonnes Pratiques

### 5.1: Réduire la taille de l'image

**Avant:**
```dockerfile
FROM openjdk:21-jdk-slim
```

**Après (plus optimisé):**
```dockerfile
FROM openjdk:21-jdk-alpine
```

Économie: ~150MB

### 5.2: Améliorer les layers

```dockerfile
# Mauvais: Change fréquent invalidates cache
COPY . .
RUN ./gradlew clean build

# Bon: Cache les dépendances
COPY build.gradle gradle.properties settings.gradle ./
COPY gradle ./gradle
RUN ./gradlew dependencies
COPY src ./src
RUN ./gradlew build
```

### 5.3: Health checks

```yaml
services:
  car-rentals:
    healthcheck:
      test: ["CMD", "curl", "-f", "http://localhost:8080/api/cars"]
      interval: 10s
      timeout: 3s
      retries: 3
      start_period: 20s
```

### 5.4: Limiter les ressources

```yaml
services:
  car-rentals:
    deploy:
      resources:
        limits:
          cpus: '1'
          memory: 512M
        reservations:
          cpus: '0.5'
          memory: 256M
```

## 📚 Commandes Docker Utiles

```bash
# Images
docker images                          # Lister les images
docker rmi <image-id>                  # Supprimer une image
docker tag <image-id> <new-name>       # Renommer une image

# Conteneurs
docker ps                              # Lister les conteneurs actifs
docker ps -a                           # Lister tous les conteneurs
docker build -t <name> .               # Construire une image
docker stop <container>                # Arrêter un conteneur
docker restart <container>             # Redémarrer
docker inspect <container>             # Voir les détails

# Nettoyage
docker system prune                    # Supprimer tout inutilisé
docker container prune                 # Supprimer conteneurs arrêtés
docker image prune                     # Supprimer images inutilisées

# Docker Compose
docker-compose build                   # Construire
docker-compose up                      # Lancer
docker-compose down                    # Arrêter et supprimer
docker-compose ps                      # Status des services
```

## 🔍 Troubleshooting

### Le conteneur s'arrête immédiatement
```bash
docker logs <container-name>
# Vérifier les erreurs dans les logs
```

### Le port 8080 est déjà utilisé
```bash
# Utiliser un autre port
docker run -p 8081:8080 car-rentals:1.0.0
```

### Build échouée
```bash
# Reconstruire sans cache
docker build --no-cache -t car-rentals:1.0.0 .
```

## 📊 Scénarios d'Apprentissage

### Scénario 1: Ajouter une base PostgreSQL
```yaml
services:
  car-rentals:
    depends_on:
      - db
  db:
    image: postgres:15
    environment:
      POSTGRES_PASSWORD: password
    ports:
      - "5432:5432"
```

### Scénario 2: Multi-stage build optimisé
Modifier le Dockerfile pour:
- Utiliser Alpine pour réduire la taille
- Copier uniquement les fichiers nécessaires
- Exécuter le JAR sans débugger

### Scénario 3: CI/CD avec GitHub Actions
Créer `.github/workflows/docker.yml` pour:
- Construire automatiquement l'image
- Pousser vers Docker Hub
- Exécuter les tests

## 📖 Références

- [Docker Documentation](https://docs.docker.com/)
- [Docker Compose Reference](https://docs.docker.com/compose/compose-file/)
- [Best Practices Docker](https://docs.docker.com/develop/dev-best-practices/)
- [Spring Boot Docker Support](https://spring.io/guides/gs/spring-boot-docker/)
