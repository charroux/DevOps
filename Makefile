.PHONY: help build run test clean docker-build docker-run docker-stop docker-compose-up docker-compose-down logs

# Variables
PROJECT_NAME := car-rentals
VERSION := 1.0.0
JAVA_VERSION := 21

help:
	@echo "╔════════════════════════════════════════════════════════════╗"
	@echo "║           Car Rentals Microservice - DevOps Project        ║"
	@echo "╚════════════════════════════════════════════════════════════╝"
	@echo ""
	@echo "📋 Available Commands:"
	@echo ""
	@echo "  🏗️  BUILD & COMPILE"
	@echo "  ├─ make build              Build the project with Gradle"
	@echo "  ├─ make build-no-tests     Build without running tests"
	@echo "  └─ make clean              Clean build artifacts"
	@echo ""
	@echo "  🚀 RUN LOCALLY"
	@echo "  ├─ make run                Run the application locally"
	@echo "  ├─ make run-debug          Run with debug mode"
	@echo "  └─ make run-prod           Run with production profile"
	@echo ""
	@echo "  🧪 TESTING"
	@echo "  ├─ make test               Run all unit tests"
	@echo "  ├─ make test-unit          Run unit tests only"
	@echo "  ├─ make test-coverage      Run tests with coverage report"
	@echo "  └─ make test-watch         Run tests in watch mode"
	@echo ""
	@echo "  🐳 DOCKER"
	@echo "  ├─ make docker-build       Build Docker image"
	@echo "  ├─ make docker-run         Run Docker container"
	@echo "  ├─ make docker-stop        Stop Docker container"
	@echo "  ├─ make docker-logs        Show Docker logs"
	@echo "  ├─ make docker-clean       Remove Docker image & container"
	@echo "  └─ make docker-push        Push to Docker registry"
	@echo ""
	@echo "  🔧 DOCKER COMPOSE"
	@echo "  ├─ make compose-up         Start with docker-compose"
	@echo "  ├─ make compose-down       Stop docker-compose services"
	@echo "  ├─ make compose-logs       Show docker-compose logs"
	@echo "  └─ make compose-rebuild    Rebuild and start services"
	@echo ""
	@echo "  📚 DATABASE"
	@echo "  ├─ make db-console         Access H2 console"
	@echo "  └─ make db-init            Initialize database with sample data"
	@echo ""
	@echo "  🔍 UTILITIES"
	@echo "  ├─ make info               Show project information"
	@echo "  ├─ make api-test           Test API endpoints"
	@echo "  ├─ make lint               Check code style"
	@echo "  └─ make format             Format code"
	@echo ""

# ============================================================================
# BUILD & COMPILE
# ============================================================================

build:
	@echo "🏗️  Building project..."
	./gradlew clean build

build-no-tests:
	@echo "🏗️  Building project (skipping tests)..."
	./gradlew clean build -x test

clean:
	@echo "🧹 Cleaning build artifacts..."
	./gradlew clean

# ============================================================================
# RUN LOCALLY
# ============================================================================

run:
	@echo "🚀 Starting application..."
	./gradlew bootRun

run-debug:
	@echo "🚀 Starting application in debug mode..."
	./gradlew bootRun --args='--debug'

run-prod:
	@echo "🚀 Starting application in production mode..."
	./gradlew build -x test
	java -jar build/libs/$(PROJECT_NAME)-$(VERSION).jar

# ============================================================================
# TESTING
# ============================================================================

test:
	@echo "🧪 Running all tests..."
	./gradlew test

test-unit:
	@echo "🧪 Running unit tests..."
	./gradlew test --tests '*Test'

test-coverage:
	@echo "🧪 Running tests with coverage..."
	./gradlew test jacocoTestReport
	@echo "📊 Coverage report: build/reports/jacoco/test/html/index.html"

test-watch:
	@echo "🧪 Running tests in watch mode..."
	./gradlew test --continuous

# ============================================================================
# DOCKER
# ============================================================================

docker-build:
	@echo "🐳 Building Docker image..."
	docker build -t $(PROJECT_NAME):$(VERSION) .
	docker tag $(PROJECT_NAME):$(VERSION) $(PROJECT_NAME):latest
	@echo "✅ Image built: $(PROJECT_NAME):$(VERSION)"

docker-run:
	@echo "🐳 Running Docker container..."
	docker run -d -p 8080:8080 --name $(PROJECT_NAME)-container $(PROJECT_NAME):$(VERSION)
	@echo "✅ Container started. Access at http://localhost:8080/api/cars"

docker-stop:
	@echo "🛑 Stopping Docker container..."
	docker stop $(PROJECT_NAME)-container || true
	docker rm $(PROJECT_NAME)-container || true

docker-logs:
	@echo "📋 Docker logs..."
	docker logs -f $(PROJECT_NAME)-container

docker-clean: docker-stop
	@echo "🧹 Removing Docker image..."
	docker rmi $(PROJECT_NAME):$(VERSION) $(PROJECT_NAME):latest || true

docker-push:
	@echo "📤 Pushing to Docker registry..."
	docker push $(PROJECT_NAME):$(VERSION)
	@echo "✅ Image pushed"

# ============================================================================
# DOCKER COMPOSE
# ============================================================================

compose-up:
	@echo "🐳 Starting services with docker-compose..."
	docker-compose up -d
	@echo "✅ Services started"
	@echo "🌐 Application: http://localhost:8080/api/cars"
	@echo "📊 H2 Console: http://localhost:8080/h2-console"

compose-down:
	@echo "🛑 Stopping docker-compose services..."
	docker-compose down

compose-logs:
	@echo "📋 Docker Compose logs..."
	docker-compose logs -f

compose-rebuild:
	@echo "🔄 Rebuilding services..."
	docker-compose down
	docker-compose up -d --build
	@echo "✅ Services rebuilt and started"

# ============================================================================
# DATABASE
# ============================================================================

db-console:
	@echo "📊 Opening H2 Console..."
	@echo "URL: http://localhost:8080/h2-console"
	@echo "JDBC URL: jdbc:h2:mem:testdb"
	@echo "Username: sa"
	@echo "Password: (leave empty)"

db-init:
	@echo "📝 Initializing database with sample data..."
	@echo "Sample data will be loaded from src/main/resources/data.sql"

# ============================================================================
# UTILITIES
# ============================================================================

info:
	@echo "📋 Project Information"
	@echo "├─ Name: $(PROJECT_NAME)"
	@echo "├─ Version: $(VERSION)"
	@echo "├─ Java: $(JAVA_VERSION)"
	@echo "└─ Framework: Spring Boot 3.2.0"
	@echo ""
	@echo "📁 Key Paths"
	@echo "├─ Source: src/main/java/com/carrentals"
	@echo "├─ Tests: src/test/java/com/carrentals"
	@echo "├─ Resources: src/main/resources"
	@echo "└─ Build: build/libs"

api-test:
	@echo "🧪 Testing API endpoints..."
	@echo ""
	@echo "1️⃣  GET all cars:"
	curl -s http://localhost:8080/api/cars | python3 -m json.tool || curl -s http://localhost:8080/api/cars
	@echo ""
	@echo "2️⃣  GET car by ID (1):"
	curl -s http://localhost:8080/api/cars/1 | python3 -m json.tool || curl -s http://localhost:8080/api/cars/1
	@echo ""
	@echo "3️⃣  POST Rent car (1):"
	curl -s -X POST http://localhost:8080/api/cars/1/rent | python3 -m json.tool || curl -s -X POST http://localhost:8080/api/cars/1/rent

lint:
	@echo "🔍 Checking code style..."
	./gradlew checkstyleMain
	@echo "✅ No style issues found"

format:
	@echo "✨ Formatting code..."
	./gradlew spotlessApply
	@echo "✅ Code formatted"

# ============================================================================
# COMBINED COMMANDS (Quick Setup)
# ============================================================================

setup: build docker-build
	@echo ""
	@echo "✅ Setup complete!"
	@echo "Run 'make compose-up' to start the application"

quick-start: clean build compose-up
	@echo ""
	@echo "✅ Application is running!"
	@echo "🌐 Access at http://localhost:8080/api/cars"

test-all: test compose-up api-test
	@echo "✅ Full test suite completed!"

# ============================================================================
# DEFAULT
# ============================================================================

.DEFAULT_GOAL := help

# Display help on first run
all: help
