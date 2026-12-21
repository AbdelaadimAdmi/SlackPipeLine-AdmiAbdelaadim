# Report — SonarQube SAST Pipeline TP

**Student:** Admi Abdelaadim  
**Repository:** `AbdelaadimAdmi/SlackPipeLine-AdmiAbdelaadim`  
**Requested branch:** `SonarQubePipeLine-AdmiAbdelaadim`

## Objective

Use SonarQube Community running in Docker to scan Java source code for security issues from a Jenkins CI pipeline.

## Work prepared

The project keeps its small Java greeting application and adds `VulnerablePatterns`, a deliberately unsafe training class illustrating SQL query concatenation, unescaped HTML, unchecked file paths, and a hard-coded password. The Jenkinsfile contains compilation, unit-check, and SonarQube analysis stages. `sonar-project.properties` defines the analysis key and source/test directories, and `compose.yaml` describes a SonarQube service with persistent data volumes.

## Configuration

SonarQube is started with `docker compose up -d sonarqube` and served on port 9000. Jenkins needs the SonarQube Scanner plugin, a server configuration named `SonarQubeLocal` pointing to the Docker service, a SonarQube token stored as a Jenkins Secret text credential, and a scanner tool named `SonarScanner`.

## Verification results

All Java sources, including the intentional examples and existing checks, compiled successfully with `javac` into a fresh temporary output directory. Jenkins build #2 completed successfully; its SonarQube Quality Gate passed and server-side processing reported success. The SonarQube overview reports 47 lines of code, one open confirmed issue, and 0.0% duplication. The issue count is reported as displayed by SonarQube; this report does not assume every intentional example is detected by the configured rules.

### Jenkins pipeline

![Successful Jenkins build and passed SonarQube Quality Gate](docs/images/pipelinesonarjenkins.png)

### SonarQube project overview

![SonarQube project overview with a passed Quality Gate](docs/images/dashboardsonar.png)

## Security note

The pipeline completed with a passed Quality Gate. The deliberately vulnerable examples are included only for the SAST exercise and must not be used with real credentials, real user input, or production services.
