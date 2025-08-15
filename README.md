# Serenity Cucumber Demo

This is a basic Java project using Serenity BDD and Cucumber for BDD automation testing.

## How to run tests

1. Build the project and run tests:
   ```
   mvn clean verify
   ```
2. Serenity reports will be generated in the `target/site/serenity` directory.

## Project Structure
- `src/test/resources/features`: Feature files written in Gherkin.
- `src/test/java/steps`: Step definitions and test runners.
- `pom.xml`: Maven configuration with dependencies for Serenity, Cucumber, and JUnit.

## References
- [Serenity BDD Documentation](https://serenity-bdd.github.io/docs/)
- [Cucumber Documentation](https://cucumber.io/docs/)
