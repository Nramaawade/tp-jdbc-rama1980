# Réponses aux questions — TP JDBC IsepCash

1. `groupId` identifie le groupe/organisation, `artifactId` le nom du projet, `version` sa version.
2. Le pilote se trouve dans `C:\\Users\\VOTRE_UTILISATEUR\\.m2\\repository\\com\\mysql\\mysql-connector-j\\9.1.0\\mysql-connector-j-9.1.0.jar` sous Windows.
3. `dependency:tree` affiche aussi les dépendances transitives nécessaires au fonctionnement du pilote MySQL.
4. `target` contient les classes compilées et les ressources générées. Il est recréé par Maven, donc `.gitignore` exclut `target/`.
5. Une connexion arrêtée ou un mauvais mot de passe déclenche une `SQLException`. Ajoutez ici le message exact obtenu sur votre ordinateur.
6. Sans Connector/J, le pilote MySQL est absent et la connexion échoue généralement avec `No suitable driver`. Notez le message exact de votre poste.
7. Un mot de passe publié peut être utilisé par d'autres pour accéder à la base. Il faut garder les vrais secrets hors de GitHub.
8. `DROP TABLE IF EXISTS` supprime l'ancienne table avant sa recréation. Sans lui, le second lancement échoue car la table existe déjà.
9. `SHOW COLUMNS` renvoie des lignes : il faut donc `executeQuery` et un `ResultSet`.
10. Le doublon déclenche une erreur de clé primaire, généralement `SQLIntegrityConstraintViolationException`.
11. Une apostrophe dans `Ndeye N'Diaye` peut casser une requête construite par concaténation. `PreparedStatement` est la vraie solution en application ; ce TP impose `Statement`.
12. Lire une colonne avant `rs.next()` provoque une exception : le curseur n'est pas encore sur une ligne.
13. `numero` est une clé primaire, donc au plus une ligne peut correspondre. Un `if` suffit.
14. `SUM` calcule dans MySQL et évite de transférer toutes les lignes pour faire le total en Java.
15. `solde = solde + 50000` calcule directement dans la base et évite une lecture puis écriture séparées qui pourraient écraser une mise à jour concurrente.
16. Sans `WHERE`, le bonus serait appliqué à tous les comptes ; le nombre de lignes affectées serait trop grand.
17. `DELETE` supprime des lignes ; `TRUNCATE` vide la table ; `DROP` supprime la table et sa structure.
18. Faire d'abord un `SELECT` avec le même `WHERE` pour vérifier les lignes visées.
19. `ville` a la valeur par défaut `Dakar`, appliquée aux lignes existantes. `courriel` accepte `NULL` et n'a pas de valeur par défaut.
20. MySQL refuse ou signale une troncature si des titulaires dépassent cinq caractères. Cela protège contre une perte de données.
21. `lister()` ne lit pas `courriel`, donc sa suppression ne le gêne pas. Supprimer `solde` casserait `lire()` qui appelle `rs.getLong("solde")`.
