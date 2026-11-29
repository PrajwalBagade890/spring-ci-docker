# Spring Boot CI/CD with Docker Hub
Java 21, Maven, Spring Boot, JUnit, GitHub Actions and Docker.

## Run locally
```bash
mvn clean test
mvn package -DskipTests
java -jar target/app.jar
```
Open http://localhost:8080/hello. Expected: `Hello from Spring Boot CI/CD!`.

## Docker locally
```bash
docker build -t spring-ci-docker .
docker run --rm -p 8080:8080 spring-ci-docker
```
## GitHub and Docker Hub setup
1. Create a Docker Hub repository named `spring-ci-docker` and a personal access token with write permission.
2. Create a GitHub repository. Under Settings > Secrets and variables > Actions, create repository secrets `DOCKERHUB_USERNAME` (Docker Hub username) and `DOCKERHUB_TOKEN` (access token).
3. In the extracted project folder, run the following (replace YOUR_USERNAME):
```bash
git init
git add .
git commit -m "Add CI tests and Docker publishing"
git branch -M main
git remote add origin https://github.com/YOUR_USERNAME/spring-ci-docker.git
git push -u origin main
```
4. Open GitHub Actions and select the workflow run. Download `surefire-test-reports` from Artifacts. Verify all steps succeed.
5. Check Docker Hub for `latest` and the commit SHA tag.
```bash
docker pull YOUR_DOCKERHUB_USERNAME/spring-ci-docker:latest
docker run --rm -p 8080:8080 YOUR_DOCKERHUB_USERNAME/spring-ci-docker:latest
```
## Task coverage
Checkout and Java setup; Maven tests and Surefire reports; executable JAR and Docker image; Docker Hub authentication via secrets and tagged push; main branch push trigger.

No credentials are included. Actual publishing requires your configured secrets and GitHub Actions run.
