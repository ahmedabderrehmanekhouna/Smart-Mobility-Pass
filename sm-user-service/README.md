# sm-user-service — Smart Mobility Pass

Port : 8100 · Base MySQL : `sm-user-db` · Java 17 · Spring Boot 4

## Lancement
1. Démarrer MySQL et adapter `username` / `password` dans `src/main/resources/application.properties`.
   La base est créée automatiquement (`createDatabaseIfNotExist=true`).
   Sinon : ``CREATE DATABASE `sm-user-db`;`` (backticks obligatoires à cause du tiret).
2. Ouvrir le projet dans IntelliJ, puis lancer `SmUserServiceApplication`
   (ou `mvn spring-boot:run`).

## Routes (tests Postman)
| Verbe | URI | Réponse |
|---|---|---|
| POST | http://localhost:8100/sm-user-service | 201 `{"status_code":201,"message":"User created"}` |
| GET | http://localhost:8100/sm-user-service/{id} | 200 utilisateur (sans mot de passe) |
| GET | http://localhost:8100/sm-user-service | 200 liste |
| PUT | http://localhost:8100/sm-user-service/{id} | 200 `{"status_code":200,"message":"User update"}` |

Exemple de corps POST/PUT :
```json
{
  "lastname": "Dupont",
  "firstname": "Jean",
  "phonenumber": "+221771234567",
  "email": "jean.dupont@gmail.com",
  "password": "Password123!",
  "role": "USER"
}
```

## Erreurs
- 400 : données invalides (champ manquant, email mal formé, rôle inconnu…)
- 404 : utilisateur introuvable
- 409 : email ou téléphone déjà utilisé
