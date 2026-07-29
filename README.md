# Faster Build Demo

This is a dummy Spring Boot project built as an example of how test suites can be run in parallel using GitHub Actions matrix strategies to achieve shorter build durations.

## Project Structure

The project contains two main packages, each with its own data models, services, and REST controllers:

- **Todo**: Manages tasks with fields like `taskName`, `completed`, `assignee`, `dueDate`, and `createdAt`.
- **Box**: Manages boxes with fields like `weight`, `isEmpty`, `color`, and `material`.

Data is managed entirely **in-memory** for simplicity and to focus on the build pipeline demonstration.

## Parallel Testing with GitHub Actions

The core of this project is the GitHub Actions workflow located in `.github/workflows/maven.yml`. It demonstrates a high-performance CI pipeline by:

1.  **Job Separation**: Splitting the workflow into `build` and `test` jobs.
2.  **Artifact Sharing**: Compiling the project once in the `build` job and sharing the `target/` directory with downstream test jobs using `actions/upload-artifact` and `actions/download-artifact`.
3.  **Matrix Strategy**: Using a GitHub Actions `matrix` to run the `box` and `todo` test suites concurrently on separate runners.
4.  **JUnit 5 Tags**: Leveraging `@Tag("box")` and `@Tag("todo")` in the test classes to filter and execute specific suites via Maven's `-Dgroups` property.

## How to Run Locally

### Build the project:
```bash
./mvnw clean package -DskipTests
```

### Run specific test suites:
To run only the **Box** suite:
```bash
./mvnw test -Dgroups=box
```

To run only the **Todo** suite:
```bash
./mvnw test -Dgroups=todo
```

## Environment
- **Java**: 25
- **Framework**: Spring Boot 4
- **Build Tool**: Maven
