# Rapport — Intégration Slack

## Objectif

Automatiser la compilation et les tests d’une application Java avec Jenkins, puis transmettre le résultat à Slack.

## Réalisation

Le fichier Jenkinsfile définit deux étapes, Compilation et Tests. Le bloc post exécute la notification Slack à la fin du pipeline. Le message contient le nom du job, le numéro d’exécution, le résultat et le lien Jenkins.

## Vérification locale

Le script de compilation a été exécuté avec le JDK installé. Les trois tests de la fonction de salutation ont réussi.

## Vérification Jenkins et Slack

L’exécution dans Jenkins et la réception dans Slack restent à vérifier sur une instance configurée. Ajouter les captures correspondantes au README après cette vérification.
