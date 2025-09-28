#  Stock API

Projet académique Spring Boot pour la **gestion de stock** (TP ISI M2 GL).  
Ce projet expose une **API REST** avec **Swagger** et utilise **MySQL 8 via Docker Compose**.

---

##  Fonctionnalités principales

- Gestion des **Marques**, **Catégories**, **Produits**, **Magasins**, **Stocks**, **Commandes**, **Clients**, **Employés**, **ArticleCommande**.
- Documentation interactive via **Swagger UI**.
- Persistance avec **Spring Data JPA / Hibernate**.
- **Base MySQL 8** gérée via **Docker Compose**.
- Architecture propre (**Controller, Service, Repository, DTO, Mapper, Util**).
- Gestion centralisée des exceptions et réponses API uniformisées.
- Compatible avec **Mac / Windows / Linux**.

---

##  Prérequis

Avant d’exécuter le projet, installez :

- [Java 17+](https://adoptium.net/)
- [Maven 3.9+](https://maven.apache.org/)
- [Docker Desktop](https://www.docker.com/) (pour la base MySQL)
- [MySQL Workbench](https://dev.mysql.com/downloads/workbench/) (facultatif pour voir le schéma)
- [Git](https://git-scm.com/)

---

##  Accès MySQL (Docker)

| Paramètre        | Valeur       |
|------------------|--------------|
| Hôte (host)      | 127.0.0.1     |
| Port exposé      | 3307          |
| Utilisateur      | stockuser     |
| Mot de passe     | Stock@2025    |
| Base de données  | stockdb       |
| Mot de passe root| Root@2025     |

 Connexion dans **MySQL Workbench** :
- **Hostname** : `127.0.0.1`
- **Port** : `3307`
- **Username** : `stockuser`
- **Password** : `Stock@2025`

Ces identifiants sont déjà utilisés dans `application.properties`.

---

##  Structure du projet

```plaintext
stock-api/
├─ capture image de mysql workbench/     → Captures Workbench
├─ capture image documentation/          → Captures Swagger
├─ src/main/java/com/isi/stock_api/
│   ├─ controller/                        → Contrôleurs REST
│   ├─ dto/                               → Objets Request/Response
│   ├─ mapper/                            → Conversion Entity ↔ DTO
│   ├─ model/                             → Entités JPA
│   ├─ repository/                        → Interfaces JPA
│   ├─ service/                           → Logique métier
│   └─ util/                              → Outils (ApiResponse, etc.)
├─ src/main/resources/application.properties → Config Spring Boot
├─ docker-compose.yml                     → Lancement MySQL avec Docker
├─ pom.xml                                 → Dépendances Maven
└─ README.md                               → Ce fichier