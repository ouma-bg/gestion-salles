# Room Management with JPA

Academic project: room and user persistence with JPA, Hibernate and H2.

## What this project demonstrates

SalleService and UtilisateurService build on AbstractCrudService. The console entry point is com.example.App; persistence is configured in META-INF/persistence.xml.

## Technology

- Java 1.8 and Maven
- `javax.persistence-api`
- `hibernate-core`
- `hibernate-validator`
- `javax.el`
- `h2`
- `slf4j-api`
- `slf4j-simple`
- `junit`

## Repository layout

| Path | Purpose |
| --- | --- |
| [gestion-salles/pom.xml](gestion-salles/pom.xml) | Build and dependency definitions |
| [gestion-salles/src/main/java/](gestion-salles/src/main/java/) | Application source |
| [gestion-salles/src/main/resources/META-INF/persistence.xml](gestion-salles/src/main/resources/META-INF/persistence.xml) | Runtime configuration |

## Local setup

Install a compatible JDK and Maven. Start any database or identity provider described above, then configure the connection locally. Spring Boot datasource values can be overridden with SPRING_DATASOURCE_URL, SPRING_DATASOURCE_USERNAME and SPRING_DATASOURCE_PASSWORD.

Commands below start at the repository root:

```bash
cd gestion-salles
mvn clean package -DskipTests
mvn compile org.codehaus.mojo:exec-maven-plugin:3.5.0:java -Dexec.mainClass=com.example.App
```

## Verification

Run `mvn test` from `gestion-salles`. This invokes the existing Maven test lifecycle; it does not imply that an automated test suite exists. Database-backed integration tests require their configured services. For Spring Boot modules, open http://localhost:8080 after startup and exercise the routes described above.

## Configuration and security

This is an academic learning project. Demonstration accounts, permissive local settings and sample secrets are unsuitable for public deployment. Keep credentials in environment variables or untracked local configuration, and review the dependency versions before deployment. Existing generated files remain tracked until a separate cleanup is approved.
