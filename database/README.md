# Base de données

PostgreSQL est configuré dans `docker-compose.yml`. Les migrations Flyway sont incluses dans le JAR du backend depuis `backend/src/main/resources/db/migration/` : le backend les applique dans l’ordre au démarrage.

`V1__initialisation.sql` initialise l’historique Flyway sans créer de tables métier. Pour chaque évolution du schéma, ajouter une migration `V2__description.sql`, `V3__description.sql`, etc., sans modifier les migrations déjà appliquées. Hibernate valide le schéma ; il ne le modifie pas.
