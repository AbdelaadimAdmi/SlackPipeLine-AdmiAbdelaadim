# Rapport — TP Pipeline SAST avec SonarQube

**Étudiant :** Admi Abdelaadim  
**Dépôt :** `AbdelaadimAdmi/SlackPipeLine-AdmiAbdelaadim`  
**Branche :** `SonarQubePipeLine-AdmiAbdelaadim`

## Objectif

Utiliser SonarQube Community exécuté dans Docker pour analyser le code Java et rechercher des problèmes de sécurité dans un pipeline CI Jenkins.

## Travail réalisé

Le projet conserve une petite application Java de salutation et ajoute `VulnerablePatterns`, une classe d’exemples volontairement vulnérables : concaténation de requêtes SQL, insertion de texte non échappé dans du HTML, chemins de fichiers non vérifiés et mot de passe écrit en dur. `DuplicatedCodeExamples` contient deux méthodes avec un bloc de calcul identique pour montrer la détection du code dupliqué. Le `Jenkinsfile` comporte des étapes de compilation, de vérification et d’analyse SonarQube. Le fichier `sonar-project.properties` définit la clé et les chemins du projet. Le fichier `compose.yaml` configure SonarQube avec des volumes Docker persistants.

## Configuration

SonarQube est exécuté dans Docker et accessible sur le port 9000. Jenkins utilise le plugin SonarQube Scanner, un serveur nommé `SonarQubeLocal`, une installation de scanner nommée `SonarScanner` et un jeton SonarQube enregistré comme credential Jenkins de type *Secret text*. Le jeton n’est pas stocké dans le dépôt.

## Résultats de vérification

Toutes les sources Java, y compris les exemples vulnérables, les blocs dupliqués et les vérifications existantes, ont été compilées avec `javac` dans un nouveau dossier temporaire. Le build Jenkins nº 2 s’est terminé avec succès : le Quality Gate SonarQube est passé et le traitement côté serveur a réussi. Le tableau de bord de cette première analyse indiquait 47 lignes de code, un problème confirmé ouvert et 0,0 % de duplication. Depuis, deux blocs de calcul identiques ont été ajoutés à `DuplicatedCodeExamples` pour provoquer une détection de duplication à la prochaine analyse. Les nouvelles métriques seront disponibles après relance du pipeline. Le nombre de problèmes de la première analyse est rapporté tel qu’affiché par SonarQube ; cela ne signifie pas que chaque exemple vulnérable est détecté par les règles configurées.

### Résultat du pipeline Jenkins

![Build Jenkins réussi et Quality Gate SonarQube passé](docs/images/pipelinesonarjenkins.png)

### Tableau de bord SonarQube

![Vue du projet SonarQube avec un Quality Gate passé](docs/images/dashboardsonar.png)

## Détection du code dupliqué

Pour illustrer l’analyse de duplication, deux méthodes contenant le même bloc de calcul ont été ajoutées dans `DuplicatedCodeExamples.java`. Après une nouvelle analyse, SonarQube affiche **27,1 % de duplication**. La capture montre également un Quality Gate échoué avec deux conditions non respectées. Cette duplication est intentionnelle pour le TP ; dans un projet réel, il faudrait extraire le code commun dans une méthode partagée. Le résultat du Quality Gate est présenté tel qu’affiché par SonarQube.

![Duplication de code détectée : 27,1 %](docs/images/duplicatedcodewithsonar.png)

## Conclusion et remarque de sécurité

Le pipeline a permis d’observer une analyse réussie, puis de montrer l’effet du code dupliqué sur les métriques et le Quality Gate. Les exemples volontairement vulnérables et dupliqués servent uniquement à l’exercice SAST. Ils ne doivent pas être utilisés avec de vrais identifiants, des données réelles ou dans un service de production.
