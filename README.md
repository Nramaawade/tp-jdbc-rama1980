# IsepCash — TP Java JDBC avec Maven

## Prérequis
- JDK 21 ou plus récent
- Maven 3.9 ou plus récent
- MySQL 8

## Préparer MySQL
Dans MySQL Workbench connecté en administrateur, exécutez :

```sql
CREATE DATABASE IF NOT EXISTS isepcash CHARACTER SET utf8mb4;
CREATE USER IF NOT EXISTS 'isep'@'localhost' IDENTIFIED BY 'isep';
GRANT ALL PRIVILEGES ON isepcash.* TO 'isep'@'localhost';
```

Si l'utilisateur existe déjà avec un autre mot de passe :
```sql
ALTER USER 'isep'@'localhost' IDENTIFIED BY 'isep';
```

## Ouvrir dans VS Code
1. Décompressez le ZIP.
2. Dans VS Code, cliquez sur **File > Open Folder**.
3. Choisissez le dossier `isepcash-jdbc`, celui qui contient `pom.xml`.

## Exécuter
Dans le terminal intégré de VS Code :

```bash
mvn clean compile
mvn exec:java
```

À la première exécution, Maven télécharge le pilote MySQL et les plugins (Internet nécessaire).

## Attention
- Le programme commence par supprimer puis recréer la table `compte`. Les anciennes données de cette table seront effacées.
- `src/main/resources/db.properties` contient les identifiants de TP `isep` / `isep`. Adaptez-les si vos paramètres MySQL sont différents.
- Le TP impose `Statement`. Dans une vraie application, préférez `PreparedStatement`.
- Les réponses aux questions sont dans `REPONSES.md`. Les messages d'erreur propres à votre poste sont à relever après les tests.
