# SonarQube SAST Pipeline TP

**Student:** Admi Abdelaadim  
**Branch:** `SonarQubePipeLine-AdmiAbdelaadim`

## Goal

Compile a small Java project, run its checks, and scan its source with SonarQube static application security testing (SAST). The `VulnerablePatterns` class intentionally demonstrates SQL injection, unescaped HTML output, unsafe file paths, and a hard-coded password. These examples are for static analysis practice only; do not deploy or reuse them in a real application.

## Project contents

- `src/main/java/app`: Java application and intentional security examples.
- `src/test/java/app`: dependency-free checks.
- `Jenkinsfile`: compile, run checks, and start a SonarScanner analysis.
- `sonar-project.properties`: project key and Java source locations.
- `compose.yaml`: SonarQube Community server with persistent Docker volumes.
- `rapport.md`: short report and current verification status.

## Run SonarQube locally with Docker

Start Docker Desktop, then from this project folder run:

```powershell
docker compose up -d sonarqube
```

Open `http://localhost:9000`. On first login, use the initial `admin` account and follow SonarQube’s prompt to change the password. Create a user token in **My Account → Security → Generate Tokens**. Store the token in Jenkins credentials; do not commit it or paste it into the repository.

## Configure Jenkins once

Install the **SonarQube Scanner** Jenkins plugin. In **Manage Jenkins → System → SonarQube servers**, add a server named `SonarQubeLocal` with URL `http://localhost:9000` and a Secret text credential containing the generated token. In **Manage Jenkins → Tools**, add a SonarQube Scanner installation named `SonarScanner` (automatic installation is fine).

Create or update a Pipeline job using **Pipeline script from SCM**, Git URL `https://github.com/AbdelaadimAdmi/SlackPipeLine-AdmiAbdelaadim.git`, branch `*/SonarQubePipeLine-AdmiAbdelaadim`, and script path `Jenkinsfile`. Jenkins must run on the same computer as the Docker-published SonarQube port, or use a reachable SonarQube server URL instead of `localhost`.

## Run the test

1. Start Docker Desktop and wait until its engine is ready.
2. In the project folder, run `docker compose up -d sonarqube`; confirm the container is running with `docker compose ps`.
3. Open `http://localhost:9000`, finish the first-login password setup, and create a SonarQube user token.
4. In Jenkins, add the SonarQube server and scanner configurations described above. Save the token as a Jenkins Secret text credential; do not put it in the Jenkinsfile.
5. In the Jenkins job, select **Configure → Pipeline script from SCM** and set the branch to `*/SonarQubePipeLine-AdmiAbdelaadim`. Save, then click **Build Now**.
6. Open the build’s **Console Output**. Confirm the **Compile**, **Unit checks**, and **SonarQube SAST** stages finish. Open `http://localhost:9000/projects` and select `sonarqube-pipeline-admiabdelaadim` to review findings.
7. Capture the Jenkins build stages and SonarQube project overview, save them as `docs/images/sonarqube-pipeline.png` and `docs/images/sonarqube-dashboard.png`, then add and push the screenshots.

If `docker compose up` reports that it cannot connect to the Docker API, Docker Desktop’s engine is not ready. Start Docker Desktop and retry the command.

## Build locally

With JDK 17 or later installed:

```powershell
New-Item -ItemType Directory -Force build/classes | Out-Null
javac -encoding UTF-8 -d build/classes src/main/java/app/GreetingService.java src/main/java/app/GreetingApp.java src/main/java/app/VulnerablePatterns.java src/test/java/app/GreetingServiceTest.java
java -cp build/classes app.GreetingServiceTest
java -cp build/classes app.GreetingApp Admi
```

## Pipeline evidence

After a successful Jenkins build, add real screenshots here and embed them below:

```markdown
![Jenkins pipeline stages](docs/images/sonarqube-pipeline.png)
![SonarQube project overview](docs/images/sonarqube-dashboard.png)
```

The screenshots must come from this SonarQube pipeline run. No screenshot is claimed until those files have been captured.
