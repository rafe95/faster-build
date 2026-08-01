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

## Porting This Pipeline to Another Project

This section explains how to replicate the build → parallel test matrix → SonarCloud pattern in any Spring Boot + Maven project.

### 1. Tag your test classes

Annotate each test class with a JUnit 5 tag matching its suite name:

```java
@Tag("payments")
class PaymentServiceTest { ... }
```

### 2. Update `pom.xml`

Add the following to `<properties>`, replacing the values with your SonarCloud organization and project key:

```xml
<sonar.organization>your-org</sonar.organization>
<sonar.host.url>https://sonarcloud.io</sonar.host.url>
```

Add both plugins inside `<build><plugins>`. Use JaCoCo **0.8.13 or later** — earlier versions do not support Java 25 class files:

```xml
<plugin>
    <groupId>org.jacoco</groupId>
    <artifactId>jacoco-maven-plugin</artifactId>
    <version>0.8.13</version>
    <executions>
        <execution>
            <id>prepare-agent</id>
            <goals><goal>prepare-agent</goal></goals>
        </execution>
        <execution>
            <id>merge-results</id>
            <phase>verify</phase>
            <goals><goal>merge</goal></goals>
            <configuration>
                <fileSets>
                    <fileSet>
                        <directory>${project.build.directory}/jacoco-reports</directory>
                        <includes><include>**/*.exec</include></includes>
                    </fileSet>
                </fileSets>
                <destFile>${project.build.directory}/jacoco.exec</destFile>
            </configuration>
        </execution>
        <execution>
            <id>post-merge-report</id>
            <phase>verify</phase>
            <goals><goal>report</goal></goals>
            <configuration>
                <dataFile>${project.build.directory}/jacoco.exec</dataFile>
            </configuration>
        </execution>
    </executions>
</plugin>
<plugin>
    <groupId>org.sonarsource.scanner.maven</groupId>
    <artifactId>sonar-maven-plugin</artifactId>
    <version>5.0.0.4389</version>
</plugin>
```

### 3. Set up the GitHub Actions workflow

Replace the `matrix.suite` values with your own tag names. The structure has three jobs:

**`build`** — compiles once and shares the output:
```yaml
build:
  runs-on: ubuntu-latest
  steps:
    - uses: actions/checkout@v4
    - uses: actions/setup-java@v4
      with: { java-version: '25', distribution: 'temurin', cache: maven }
    - run: mvn -B package -DskipTests dependency:go-offline
    - uses: actions/upload-artifact@v4
      with:
        name: build-output
        path: target/
        retention-days: 1
```

**`test`** — runs each suite in parallel and uploads its coverage:
```yaml
test:
  needs: build
  runs-on: ubuntu-latest
  strategy:
    fail-fast: false
    matrix:
      suite: [payments, orders]   # your tag names here
  steps:
    - uses: actions/checkout@v4
    - uses: actions/setup-java@v4
      with: { java-version: '25', distribution: 'temurin', cache: maven }
    - uses: actions/download-artifact@v4
      with: { name: build-output, path: target/ }
    - run: mvn -B test -Dgroups=${{ matrix.suite }} -DfailIfNoTests=false
    - if: always()
      uses: actions/upload-artifact@v4
      with:
        name: jacoco-${{ matrix.suite }}
        path: target/jacoco.exec
```

**`sonar`** — waits for all suites, merges coverage, reports to SonarCloud:
```yaml
sonar:
  needs: [test]
  runs-on: ubuntu-latest
  steps:
    - uses: actions/checkout@v4
      with: { fetch-depth: 0 }
    - uses: actions/setup-java@v4
      with: { java-version: '25', distribution: 'temurin', cache: maven }
    - uses: actions/download-artifact@v4
      with: { name: build-output, path: target/ }
    - uses: actions/download-artifact@v4
      with: { name: jacoco-payments, path: target/jacoco-reports/payments/ }
    - uses: actions/download-artifact@v4
      with: { name: jacoco-orders, path: target/jacoco-reports/orders/ }
    - env:
        GITHUB_TOKEN: ${{ secrets.GITHUB_TOKEN }}
        SONAR_TOKEN: ${{ secrets.SONAR_TOKEN }}
      run: mvn -B verify sonar:sonar -DskipTests -Dsonar.projectKey=your-project-key
```

> Each suite needs its own `download-artifact` step pointing to a separate subdirectory under `target/jacoco-reports/`. This prevents the `.exec` files from overwriting each other before the merge.

### 4. Configure SonarCloud

1. Create the project in [sonarcloud.io](https://sonarcloud.io) if it does not exist yet.
2. Go to **Administration → Analysis Method** and **disable Automatic Analysis** — it conflicts with CI-based analysis.
3. Generate a token at **My Account → Security → Generate Tokens**.
4. Add the token as a repository secret in GitHub: **Settings → Secrets and variables → Actions → New repository secret**, name it `SONAR_TOKEN`.
