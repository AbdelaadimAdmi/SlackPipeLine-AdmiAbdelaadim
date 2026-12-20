# Rapport — Intégration Slack

**Étudiant :** Salaheddine Manaa

## Objectif

Automatiser la compilation et les tests d’une application Java avec Jenkins, puis transmettre le résultat du build à Slack.

## Environnement

- Windows, Jenkins 2.580.3 dans Docker
- Plugins : Pipeline, Git, Slack Notification
- Workspace Slack `salah`, canal `#jenkins-test`, app Slack `jenkins`
- Job Jenkins : `TP-Slack-Salaheddine`

## Réalisation

Le `Jenkinsfile` définit deux étapes :

1. **Compilation** — `javac` compile `Greeting.java` et `GreetingTest.java` dans `build/classes`.
2. **Tests** — exécution de `GreetingTest` : **3 tests réussis**.

Le bloc `post { always { ... } }` appelle `slackSend` avec le nom du job, le numéro du build, le résultat et le lien Jenkins. La couleur du message est verte si le build réussit, rouge sinon.

## Configuration Slack

1. Création d’une app Slack `jenkins` sur api.slack.com avec les scopes `chat:write` et `channels:read`, puis installation dans le workspace.
2. Création du canal `#jenkins-test` et invitation du bot (`/invite @jenkins`).
3. Dans Jenkins : identifiant *Secret text* `slack-bot-token` contenant le Bot User OAuth Token (`xoxb-…`).
4. *Manage Jenkins → System → Slack* : workspace `salah`, identifiant `slack-bot-token`, canal `#jenkins-test`, option **Custom slack app bot user** cochée. Le test de connexion affiche **Success**.

## Problèmes rencontrés et solutions

| Problème | Cause | Solution |
|---|---|---|
| Test de connexion : `Response Code: 404` | Utilisation de l’ancienne intégration « Jenkins CI » (webhook `…/services/hooks/jenkins-ci`), abandonnée par Slack | Passage à une app Slack moderne avec bot token `xoxb-` et option *Custom slack app bot user* |
| Nom de canal `#jenkins` refusé | Nom déjà pris par l’utilisateur bot `@jenkins` | Création du canal `#jenkins-test` |
| `invalid_auth` | Token incorrect enregistré dans l’identifiant Jenkins | Nouveau copier-coller du Bot User OAuth Token |
| Build : `credential with the provided ID (jenkins-bot) could not be found` | Le pipeline utilisait une ancienne configuration globale | Paramètres explicites dans le Jenkinsfile : `teamDomain`, `tokenCredentialId: 'slack-bot-token'`, `botUser: true` |

## Résultat

Le pipeline se termine avec `Finished: SUCCESS` : la compilation réussit, les 3 tests passent, et la notification apparaît dans `#jenkins-test`. Les captures sont dans le [README](README.md#captures-dexécution).

## Conclusion

Ce TP montre comment brancher un pipeline Jenkins sur Slack pour que l’équipe voie immédiatement le résultat de chaque build. Les anciens webhooks Slack ne fonctionnent plus : il faut une app Slack avec un bot token, rangé dans les identifiants Jenkins et jamais écrit dans le code.