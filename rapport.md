# Rapport — TP Intégration Slack

**Étudiant :** Admi Abdelaadim  
**Dépôt :** `AbdelaadimAdmi/SlackPipeLine-AdmiAbdelaadim`  
**Branche Jenkins :** `main`

## Objectif

Mettre en place un pipeline Jenkins qui compile et vérifie une application Java, exécute une démonstration, puis envoie le résultat du build dans Slack.

## Application

L’application Java est organisée dans le package `app`. `GreetingService` prépare le message, `GreetingApp` fournit le point d’entrée en ligne de commande et `GreetingServiceTest` vérifie le comportement attendu. Le projet n’utilise pas de dépendances externes.

La compilation locale a précédemment réussi avec `scripts/build.ps1`; quatre vérifications avaient réussi et l’application affichait `Bonjour Jenkins !`. Ce résultat concerne la vérification locale rapportée précédemment.

## Configuration Jenkins et Slack

Le job Jenkins `tp-slack` récupère son `Jenkinsfile` depuis le dépôt GitHub sur la branche `main`. La connexion Slack de Jenkins a été validée avec le bouton **Test Connection**. Le jeton du bot est stocké dans un identifiant de credential Jenkins `slack-bot-tp` et n’est pas inclus dans le dépôt.

Le bot a été invité dans le canal Slack. Un ancien réglage du pipeline pointait toutefois vers `#jenkins-test` et un domaine d’espace de travail obsolète, ce qui a provoqué `channel_not_found`.

## Résultats des builds Jenkins

Le premier lancement a échoué car le job cherchait une branche `master` inexistante. Le job a ensuite été configuré sur `main` et a chargé le Jenkinsfile depuis GitHub.

Le build suivant a échoué à l’étape de compilation : Jenkins ne trouvait pas l’exécutable `powershell` (`CreateProcess error=2`). Les étapes de tests et de démonstration ont donc été ignorées. La notification Slack a également échoué avec `channel_not_found`.

Pour corriger ces problèmes, le Jenkinsfile local a été modifié afin d’utiliser des étapes Windows `bat` pour compiler, tester et lancer la démonstration. Le canal Slack y a été remplacé par `#new-channel`, en laissant le domaine de l’espace de travail provenir de la configuration globale Jenkins.

## État et suite

Les corrections du Jenkinsfile et les changements du README sont présents dans le dossier de travail, mais leur commit et leur push n’ont pas abouti : Windows a refusé la création de `.git/index.lock`. Le dernier build observé a donc encore utilisé l’ancien Jenkinsfile. Il faut libérer le verrou Git, pousser les corrections sur `main`, relancer `tp-slack`, puis vérifier que compilation, tests, démonstration et notification Slack réussissent. Les captures du build final doivent être prises après cette relance.

## Conclusion

La connexion entre Jenkins et Slack a été établie, et le pipeline récupère le dépôt sur `main`. Le build complet avec le Jenkinsfile corrigé reste à confirmer après le commit, le push et une nouvelle exécution Jenkins.
