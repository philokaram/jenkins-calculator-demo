# Calculator CI/CD Pipeline Demo

## Overview
This is a simple calculator application demonstrating CI/CD pipeline implementation with Jenkins.

## Features
- Basic arithmetic operations (add, subtract, multiply, divide)
- Advanced operations (power, square root, modulo)
- Comprehensive unit tests with JUnit 5
- Jenkins pipeline for automated build and test

## Prerequisites
- Java 11 or higher
- Maven 3.6+
- Jenkins with Maven and Git plugins
- Git

## Local Development

### Clone the repository
\`\`\`bash
git clone https://github.com/philokaram/calculator-ci-pipeline.git
cd calculator-ci-pipeline
\`\`\`

### Build the project
\`\`\`bash
mvn clean compile
\`\`\`

### Run tests
\`\`\`bash
mvn test
\`\`\`

## Jenkins Pipeline Setup

1. **Install Required Jenkins Plugins:**
   - Pipeline plugin
   - Git plugin
   - Maven Integration plugin
   - JUnit plugin

2. **Configure Tools in Jenkins:**
   - Go to Manage Jenkins → Global Tool Configuration
   - Add JDK 11
   - Add Maven 3.8.1

3. **Create New Pipeline Job:**
   - New Item → Pipeline
   - Under Pipeline section:
     - Definition: Pipeline script from SCM
     - SCM: Git
     - Repository URL: `https://github.com/philokaram/calculator-ci-pipeline.git`
     - Branch: main
     - Script Path: Jenkinsfile

4. **Run the Pipeline:**
   - Click "Build Now"

## Pipeline Stages
1. **Clone Repository** - Fetches code from GitHub
2. **Clean Workspace** - Cleans previous builds
3. **Build Project** - Compiles the Java code
4. **Run Unit Tests** - Executes JUnit tests
5. **Generate Test Report** - Produces test reports

## Test Results
View test results in Jenkins:
- Console Output
- Test Result Trends
- Detailed Test Reports