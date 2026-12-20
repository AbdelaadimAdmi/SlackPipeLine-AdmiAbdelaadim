# TP DevOps — Intégration Slack

Ce projet Java compile une petite application de salutation et exécute ses tests avec Jenkins. Le pipeline publie ensuite le résultat dans Slack.

## Prérequis

- JDK 17
- Jenkins avec un agent disposant du JDK et du plugin Slack Notification
- Une intégration Slack configurée dans Jenkins, avec accès au canal `#jenkins`

## Exécution locale

Sous Windows, lancer :

```powershell
./scripts/build.ps1
```

Sous Linux ou macOS :

```sh
sh scripts/build.sh
```

Pour lancer l’application après compilation :

```sh
java -cp build/classes Greeting Salah
```

## Exécution Jenkins

Créer un job Pipeline depuis le dépôt Git, sélectionner la branche du TP et utiliser `Jenkinsfile` comme chemin du script. Lancer le job. Le pipeline compile les sources, exécute les tests et envoie le résultat à Slack dans le bloc `post`.

Le canal est défini dans le Jenkinsfile. Adapter sa valeur au canal du cours si nécessaire. Les paramètres de l’intégration Slack restent dans Jenkins.

## Captures d’exécution

À compléter après une exécution réelle dans Jenkins et Slack.

- Vue du pipeline Jenkins avec les étapes terminées
- Notification reçue dans Slack

Placer les images dans `docs/images/` et les intégrer ici avec la syntaxe Markdown `![Pipeline Jenkins](docs/images/jenkins.png)` et `![Notification Slack](docs/images/slack.png)`.

## Rapport

Voir [rapport.md](rapport.md).
