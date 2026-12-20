# TP DevOps — Intégration Slack

**Étudiant :** Salaheddine Manaa — **Branche :** `SlackPipeLine-SalaheddineManaa`

Ce projet Java compile une petite application de salutation et exécute ses tests avec Jenkins. Le pipeline publie ensuite le résultat dans Slack.

## Prérequis

- JDK 17
- Jenkins (2.580.3, Docker) avec les plugins Pipeline, Git et Slack Notification
- Une app Slack (bot `jenkins`, scope `chat:write`) invitée dans le canal `#jenkins-test`
- Un identifiant Jenkins de type *Secret text* `slack-bot-token` contenant le Bot User OAuth Token (`xoxb-…`)

## Exécution locale

Sous Windows :

```powershell
./scripts/build.ps1
```

Sous Linux ou macOS :

```sh
sh scripts/build.sh
```

Lancer l’application après compilation :

```sh
java -cp build/classes Greeting Salah
```

## Exécution Jenkins

Job Pipeline `TP-Slack-Salaheddine` : *Pipeline script from SCM*, dépôt Git, branche `SlackPipeLine-SalaheddineManaa`, script `Jenkinsfile`.
Le pipeline exécute les étapes **Compilation** et **Tests**, puis envoie le résultat dans `#jenkins-test` (bloc `post`, `slackSend` avec `botUser: true` et `tokenCredentialId: 'slack-bot-token'`).

## Captures d’exécution

### Test de connexion Jenkins → Slack (message de test reçu)
![Test de connexion Slack](docs/images/01-test-connexion.png)

### Console du pipeline Jenkins (build #3)
Log complet : [docs/console-build-3.txt](docs/console-build-3.txt). Extrait :

```text
Checking out Revision 0672a737d4327a09f3dca60655acf6376cb7198c (refs/remotes/origin/SlackPipeLine-SalaheddineManaa)
[Pipeline] { (Compilation)
+ javac -encoding UTF-8 -d build/classes src/main/java/Greeting.java src/test/java/GreetingTest.java
[Pipeline] { (Tests)
+ java -cp build/classes GreetingTest
3 tests réussis.
[Pipeline] slackSend
Slack Send Pipeline step running, values are - baseUrl: <empty>, teamDomain: salah, channel: #jenkins-test, color: good, botUser: true, tokenCredentialId: slack-bot-token, notifyCommitters: false, iconEmoji: <empty>, username: <empty>, timestamp: <empty>
Finished: SUCCESS
```

### Build #3 réussi dans Jenkins
![Stage View Jenkins](docs/images/03-pipeline.png)

### Notification du build #3 reçue dans Slack
![Notification Slack](docs/images/04-slack.png)

## Rapport

Voir [rapport.md](rapport.md).