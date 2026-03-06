#!/bin/bash

# ========================================================================
# Car Rentals - Setup Script
# Initializes the project and verifies all dependencies
# ========================================================================

set -e  # Exit on error

# Colors for output
GREEN='\033[0;32m'
BLUE='\033[0;34m'
YELLOW='\033[1;33m'
RED='\033[0;31m'
NC='\033[0m' # No Color

echo -e "${BLUE}╔════════════════════════════════════════════════════════════╗${NC}"
echo -e "${BLUE}║        Car Rentals Microservice - Setup Script             ║${NC}"
echo -e "${BLUE}╚════════════════════════════════════════════════════════════╝${NC}"
echo ""

# ========================================================================
# Check Java
# ========================================================================
echo -e "${BLUE}[1/5]${NC} Checking Java installation..."

if ! command -v java &> /dev/null; then
    echo -e "${RED}❌ Java is not installed${NC}"
    echo "Install Java 21:"
    echo "  macOS: brew install openjdk@21"
    echo "  Ubuntu: sudo apt-get install openjdk-21-jdk"
    echo "  Windows: Download from https://www.oracle.com/java/technologies/downloads/"
    exit 1
fi

JAVA_VERSION=$(java -version 2>&1 | head -1)
echo -e "${GREEN}✅ Java installed: $JAVA_VERSION${NC}"

# ========================================================================
# Check Gradle
# ========================================================================
echo ""
echo -e "${BLUE}[2/5]${NC} Checking Gradle..."

if [ ! -f "gradlew" ]; then
    echo -e "${RED}❌ gradlew not found${NC}"
    echo "Make sure you're in the project root directory"
    exit 1
fi

echo -e "${GREEN}✅ Gradle wrapper found${NC}"

# ========================================================================
# Make gradlew executable
# ========================================================================
echo ""
echo -e "${BLUE}[3/5]${NC} Making gradlew executable..."

chmod +x gradlew
echo -e "${GREEN}✅ gradlew is now executable${NC}"

# ========================================================================
# Clean and Build
# ========================================================================
echo ""
echo -e "${BLUE}[4/5]${NC} Building the project..."

./gradlew clean build --warning-mode=none > /dev/null 2>&1 || {
    echo -e "${RED}❌ Build failed${NC}"
    echo "Run: ./gradlew build for more details"
    exit 1
}

echo -e "${GREEN}✅ Project built successfully${NC}"

# ========================================================================
# Check Docker (optional)
# ========================================================================
echo ""
echo -e "${BLUE}[5/5]${NC} Checking Docker (optional)..."

if command -v docker &> /dev/null; then
    DOCKER_VERSION=$(docker --version)
    echo -e "${GREEN}✅ Docker installed: $DOCKER_VERSION${NC}"
else
    echo -e "${YELLOW}⚠️  Docker is not installed (optional)${NC}"
    echo "Docker is recommended for the DevOps exercises"
    echo "Install from: https://docs.docker.com/get-docker/"
fi

# ========================================================================
# Summary
# ========================================================================
echo ""
echo -e "${GREEN}╔════════════════════════════════════════════════════════════╗${NC}"
echo -e "${GREEN}║              ✅ Setup Complete!                            ║${NC}"
echo -e "${GREEN}╚════════════════════════════════════════════════════════════╝${NC}"
echo ""
echo "📚 Next Steps:"
echo "  1. Read GETTING_STARTED.md for a quick overview"
echo "  2. Run: make run"
echo "  3. Visit: http://localhost:8080/api/cars"
echo ""
echo "📋 Available commands:"
echo "  make help              - Show all available commands"
echo "  make run               - Start the application"
echo "  make test              - Run all tests"
echo "  make compose-up        - Start with Docker Compose"
echo ""
echo "📖 Documentation:"
echo "  - GETTING_STARTED.md   - Quick start guide"
echo "  - README.md            - Full documentation"
echo "  - DOCKER_GUIDE.md      - Docker and deployment guide"
echo "  - EXERCISES.md         - Learning exercises"
echo ""
