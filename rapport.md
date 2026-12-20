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

## Verification status

The Jenkinsfile and project configuration have been prepared. A SonarQube scan and pipeline screenshot have not yet been produced, so no analysis findings or successful CI result are claimed. The requested branch creation also needs to be retried: Git denied creation of the local branch reference with a permission error. After the Git lock/permission issue is cleared, create `SonarQubePipeLine-AdmiAbdelaadim`, commit and push these files, configure Jenkins as above, then run the job and capture its pipeline and SonarQube results in `docs/images/`.

## Security note

The intentionally vulnerable examples are included only to produce material for the SAST exercise. They must not be used with real credentials, real user input, or production services.
