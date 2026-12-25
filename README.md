# Veyla Hijabs

Veyla Hijabs est une boutique en ligne de hijabs. Le projet prévoit des recommandations et une aide au choix des couleurs. Ce dépôt contient le socle technique : les fonctionnalités métier et l’algorithme d’analyse des couleurs viendront avec les User Stories.

## Stack et architecture

| Dossier | Rôle |
| --- | --- |
| `backend/` | Monolithe modulaire : Java 17, Maven, Spring Boot 3.5, Spring Modulith, Web, Validation, Data JPA, Security, Actuator et Springdoc OpenAPI. |
| `frontend/` | Angular 21, TypeScript, SCSS et routage. `core/` pour les services globaux, `shared/` pour les éléments réutilisables et `features/` pour les domaines métier. |
| `ai-service/` | Service indépendant Python 3.12, FastAPI et Uvicorn ; `schemas/` pour les contrats HTTP, `services/` pour les futurs traitements. |
| `database/` | Documentation PostgreSQL 16 et Flyway. Les migrations sont dans `backend/src/main/resources/db/migration/`. |
| `docker/` | Dockerfiles des trois applications ; orchestration dans `docker-compose.yml` à la racine. |
| `docs/`, `.github/workflows/` | Emplacements pour les diagrammes UML, le cahier des charges, la présentation et les futurs workflows. |

Les modules Java sont `auth`, `utilisateur`, `catalogue`, `stock`, `panier`, `commande`, `paiement`, `favori`, `analyse`, `recommandation` et `common`. Les dossiers internes `entity`, `repository`, `service`, `controller`, `dto` et `mapper` sont prêts à accueillir le code. Côté Angular, les domaines correspondants ont chacun un dossier sous `features/` ; ajouter leurs routes et composants standalone à mesure que les fonctionnalités arrivent.

## Lancer le projet avec Docker

Prérequis : Git, Docker en cours d’exécution et Docker Compose v2 ou ultérieur. Depuis la racine :

```powershell
Copy-Item .env.example .env # Sous macOS/Linux : cp .env.example .env
```

Définir `POSTGRES_PASSWORD` dans `.env`, puis lancer :

```sh
docker compose up --build -d --wait
docker compose ps
```

| Service | Adresse par défaut |
| --- | --- |
| Angular | [localhost:4200](http://localhost:4200/) |
| Spring Boot — santé | [localhost:8080/actuator/health](http://localhost:8080/actuator/health) |
| Spring Boot — Swagger / OpenAPI | [swagger-ui.html](http://localhost:8080/swagger-ui.html) · [JSON](http://localhost:8080/v3/api-docs) |
| FastAPI — santé | [localhost:8000/health](http://localhost:8000/health) renvoie HTTP `200` et `{"status":"ok"}` |
| FastAPI — Swagger / OpenAPI | [docs](http://localhost:8000/docs) · [JSON](http://localhost:8000/openapi.json) |
| PostgreSQL | `localhost:5432` |

Le backend autorise uniquement la santé et la documentation API au démarrage. Aucun compte n’est provisionné. Flyway applique les migrations au démarrage ; Hibernate valide le schéma. `docker compose logs -f backend` affiche les logs du backend. `docker compose down` arrête les services en conservant le volume PostgreSQL.

## Variables d’environnement

| Variable | Valeur par défaut avec Compose / usage |
| --- | --- |
| `POSTGRES_DB` | `veyla_hijabs` — nom de la base. |
| `POSTGRES_USER` | `veyla` — rôle PostgreSQL. |
| `POSTGRES_PASSWORD` | Obligatoire ; définir une valeur locale dans `.env`. |
| `DB_HOST` | `postgres` dans Compose ; `localhost` pour Spring Boot en local. |
| `DB_PORT` | `5432` — port publié côté hôte ; sans effet sur le port interne de PostgreSQL. |
| `BACKEND_PORT`, `FRONTEND_PORT`, `AI_PORT` | `8080`, `4200`, `8000` — ports hôte dans Compose ; changer en cas de conflit. |

Compose charge `.env` automatiquement. Hors Compose, définir les variables nécessaires dans la session ou la configuration de lancement de l’IDE : Spring Boot ne charge pas `.env` automatiquement. Les variables `POSTGRES_*` initialisent un volume PostgreSQL neuf ; les modifier dans `.env` ne change pas le rôle ni son mot de passe dans un volume existant. `.env` et les secrets ne doivent jamais être ajoutés à Git.

## Développement local

Prérequis supplémentaires : JDK 17, Maven 3.9.6+, Node.js 24 avec npm, et Python 3.12 avec pip. Pour développer le backend, démarrer uniquement PostgreSQL depuis la racine :

```sh
docker compose up -d --wait postgres
```

**Backend** — depuis `backend/`, avec les mêmes paramètres PostgreSQL que dans `.env` (exemple PowerShell) :

```powershell
$env:POSTGRES_DB = 'veyla_hijabs'
$env:POSTGRES_USER = 'veyla'
$env:POSTGRES_PASSWORD = Read-Host 'Mot de passe PostgreSQL local' -MaskInput # PowerShell 7+
# Si le port publié a changé : $env:DB_PORT = '5436'
mvn -B -ntp -itr verify
mvn -itr spring-boot:run
```

Sous PowerShell 5.1, utiliser la configuration de lancement de l’IDE pour le mot de passe, ou une session Bash avec `read -rs POSTGRES_PASSWORD` puis `export POSTGRES_PASSWORD`. Le test Maven vérifie la détection et les frontières des modules Spring Modulith sans PostgreSQL.

**Frontend** — depuis `frontend/` :

```sh
npm ci
npm run build
npm start
```

**Service IA** — depuis `ai-service/` (PowerShell) :

```powershell
python -m venv .venv
.\.venv\Scripts\python.exe -m pip install -r requirements.txt
.\.venv\Scripts\python.exe -m uvicorn main:app --reload --port 8000
```

Sous macOS/Linux, utiliser `.venv/bin/python` à la place de `.\.venv\Scripts\python.exe`.
