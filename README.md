# TP DevOps — Intégration Slack

**Étudiant :** Salaheddine Manaa  
**Branche :** `SlackPipeLine-SalaheddineManaa`

## Projet

Application Java en ligne de commande qui salue un prénom. Le code sépare le formatage (`GreetingService`) du point d’entrée (`GreetingApp`) et les vérifications automatisées (`GreetingServiceTest`). Le projet n’a pas de dépendance externe.

## Prérequis et lancement local

JDK 17 ou supérieur, avec `java` et `javac` disponibles dans le PATH.

```powershell
./scripts/build.ps1
java -cp build/classes app.GreetingApp Salaheddine
```

Sous Linux/macOS : `sh scripts/build.sh`, puis `java -cp build/classes app.GreetingApp Salaheddine`.

## Pipeline Jenkins

Le `Jenkinsfile` compile toutes les sources, lance les vérifications, exécute une démonstration, puis publie le résultat dans Slack, même si une étape échoue. Pour la notification, installer le plugin Slack Notification et configurer dans Jenkins l’identifiant *Secret text* `slack-bot-tp` avec le jeton du bot; le bot doit pouvoir publier dans `#jenkins-test` du workspace `salah`.

Configurer un job Pipeline depuis SCM sur la branche `SlackPipeLine-SalaheddineManaa`, avec `Jenkinsfile` comme script. Ne pas placer le jeton Slack dans le dépôt.

## Rapport et preuves

Le [rapport](rapport.md) décrit la configuration et le résultat. Les images ci-dessous proviennent des captures déjà présentes dans le dépôt et illustrent le test de connexion et un build Jenkins/Slack antérieur. Elles ne documentent pas l’exécution de cette version restructurée; relancer Jenkins pour produire des captures correspondant au nouveau build.

### Connexion Jenkins à Slack

![Test de connexion Slack](docs/images/01-test-connexion.png)

### Vue du pipeline Jenkins

![Pipeline Jenkins, capture antérieure](docs/images/03-pipeline.png)

### Notification Slack

![Notification Slack, capture antérieure](docs/images/04-slack.png)

[Log antérieur du build #3](docs/console-build-3.txt).

