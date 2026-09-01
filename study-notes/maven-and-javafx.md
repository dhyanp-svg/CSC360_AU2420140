# Build Tools and JavaFX

Maven standardises a Java project's build. Its `pom.xml` declares the project identity, Java version, dependencies, plugins, and build settings. The standard folders are `src/main/java` for application code and `src/test/java` for tests.

JavaFX is no longer bundled with every JDK, so a build configuration often declares the JavaFX modules needed by the application. Maven can then download compatible dependencies and run the project consistently on another machine.

Useful commands include:

```bash
mvn compile
mvn test
mvn package
```
