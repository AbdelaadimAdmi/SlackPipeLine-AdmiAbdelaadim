# TP DevOps — Intégration Slack

**Étudiant :** Admi Abdelaadim  
**Branche :** `main`

## Projet

Application Java en ligne de commande qui salue un prénom. Le code sépare le formatage (`GreetingService`) du point d’entrée (`GreetingApp`) et les vérifications automatisées (`GreetingServiceTest`). Le projet n’a pas de dépendance externe.

## Prérequis et lancement local

JDK 17 ou supérieur, avec `java` et `javac` disponibles dans le PATH.

```powershell
./scripts/build.ps1
java -cp build/classes app.GreetingApp Admi
```

Sous Linux/macOS : `sh scripts/build.sh`, puis `java -cp build/classes app.GreetingApp Admi`.

## Pipeline Jenkins

Le `Jenkinsfile` compile toutes les sources, lance les vérifications, exécute une démonstration, puis publie le résultat dans Slack, même si une étape échoue. Pour la notification, installer le plugin Slack Notification et configurer dans Jenkins l’identifiant *Secret text* `slack-bot-tp` avec le jeton du bot; le bot doit pouvoir publier dans `#jenkins-test` du workspace `tp`.

Configurer un job Pipeline depuis SCM sur la branche `main`, avec `Jenkinsfile` comme script. Ne pas placer le jeton Slack dans le dépôt.

## Rapport et preuves

Le rapport décrit la configuration et le résultat. Les images illustrent le test de connexion et un build Jenkins/Slack antérieur.


