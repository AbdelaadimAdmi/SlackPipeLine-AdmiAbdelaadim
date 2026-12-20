# Rapport — Intégration Slack

**Étudiant :** Salaheddine Manaa  
**Branche :** `SlackPipeLine-SalaheddineManaa`

## Objectif

Automatiser la compilation et les vérifications d’une application Java avec Jenkins, puis transmettre le résultat du pipeline à un canal Slack.

## Application et pipeline

L’application a été réorganisée en trois classes sous `app` : `GreetingService` contient la logique de salutation, `GreetingApp` fournit une interface en ligne de commande, et `GreetingServiceTest` vérifie les cas limites sans bibliothèque externe. Le pipeline comporte trois étapes : compilation de toutes les sources, exécution de quatre vérifications et démonstration avec le nom `Jenkins`. Le bloc `post { always { ... } }` envoie le statut et l’URL du build à Slack.

## Configuration nécessaire

Jenkins doit disposer des plugins Pipeline, Git et Slack Notification ainsi que d’un JDK. Créer une app Slack autorisée à publier dans le canal `#jenkins-test`, inviter le bot dans ce canal, puis enregistrer son Bot User OAuth Token dans Jenkins sous l’identifiant Secret text `slack-bot-tp`. Le workspace est configuré sous le domaine `salah`. Le secret n’est pas stocké dans le dépôt.

Créer un job Pipeline depuis SCM pointant vers la branche `SlackPipeLine-SalaheddineManaa` et le fichier `Jenkinsfile`.

## Vérification locale

Commande exécutée : `./scripts/build.ps1` avec Temurin JDK 25. Résultat : compilation réussie et **4 vérifications réussies**. La commande `java -cp build/classes app.GreetingApp Jenkins` affiche `Bonjour Jenkins !`.

## Captures et limites

Les captures référencées dans le README et le journal `docs/console-build-3.txt` existaient dans le dépôt avant cette restructuration et concernent un build antérieur. Jenkins et Slack n’ont pas été exécutés depuis cette session; les preuves d’un nouveau build devront être capturées après exécution du pipeline mis à jour.

## Conclusion

Le projet restructuré compile localement et ses vérifications réussissent. Jenkins peut compiler et tester les mêmes sources, puis signaler son statut à Slack à condition que le plugin, le canal et l’identifiant de jeton soient configurés sur l’instance.

