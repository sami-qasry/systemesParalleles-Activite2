# **Projet Banque — Microservice pédagogique (Spring Boot)**

**Résumé du projet :**  
Ce projet est un **exemple pédagogique de microservice Spring Boot** pour la gestion de comptes bancaires. Il illustre la création de comptes (CRUD), l’exposition via **API REST**, **GraphQL**, **Spring Data REST** avec projections et la documentation **OpenAPI/Swagger**.

Le projet met en pratique les concepts suivants : entités JPA, repositories Spring Data, DTOs et mappers, couche service, contrôleurs REST, tests unitaires et d’intégration, GraphQL et documentation OpenAPI.

---

## **Sommaire**

- [Objectif](#objectif)  
- [Architecture globale](#architecture-globale)  
- [Structure du projet](#structure-du-projet)  
- [Démarrage rapide](#démarrage-rapide)  
- [Endpoints REST & GraphQL](#endpoints-rest--graphql)  
- [Spring Data REST & Projections](#spring-data-rest--projections)  
- [DTOs & Mappers](#dtos--mappers)  
- [Tests](#tests)  
- [Dépendances clés](#dépendances-clés)  

---

## **Objectif**

- Démontrer la création d’un microservice simple pour la gestion de comptes.  
- Fournir plusieurs interfaces : REST, GraphQL et Spring Data REST.  
- Illustrer les bonnes pratiques : couche service, repository, DTOs, mappers, tests, documentation.

---

## **Architecture globale**

**Langage & Framework :** Java 17, Spring Boot 3.x  
**Principales dépendances :** Spring Web, Spring Data JPA, Spring Data REST, H2, Lombok, Spring GraphQL, springdoc-openapi  
**Tests :** JUnit (`spring-boot-starter-test`)  

**Schéma des couches (ASCII)** :

Client (Postman / Browser)
|
v
Controller (/api/comptes) <-- REST + Spring Data REST (/comptes)
|
v
Service (logique métier)
|
v
Repository (Spring Data JPA / Spring Data REST)
|
v
H2 (in-memory) — jdbc:h2:mem:testdb

yaml
Copier le code

---

## **Structure du projet (principale)**

src/
main/
java/com/example/banque/
controllers/ # CompteController.java
dto/ # CompteDTO.java
entities/ # Compte.java
graphql/ # CompteGraphQLController.java + schema.graphqls
mappers/ # CompteMapper.java
projections/ # CompteProjection.java
repositories/ # CompteRepository.java
services/ # interfaces + impl/CompteServiceImpl.java
resources/
application.properties
graphql/schema.graphqls
test/
java/com/example/banque/
CompteRepositoryTest.java
CompteControllerIntegrationTest.java

markdown
Copier le code

**Fichiers clés :**  
- Entité : `Compte.java`  
- DTO : `CompteDTO.java`  
- Mapper : `CompteMapper.java`  
- Repository : `CompteRepository.java`  
- Controller REST : `CompteController.java`  
- Controller GraphQL : `CompteGraphQLController.java`  
- Projection : `CompteProjection.java`  

---

## **Démarrage rapide**

### **Prérequis**
- Java 17  
- Maven  

### **Lancer l’application**

```powershell
# Depuis la racine du projet
mvn spring-boot:run

# Ou construire et exécuter le jar
mvn clean package
java -jar target/banque-0.0.1-SNAPSHOT.jar
Points d’accès utiles
Service	URL
API REST	http://localhost:8080/api/comptes
Spring Data REST	http://localhost:8080/comptes
Swagger / OpenAPI	http://localhost:8080/swagger-ui.html
http://localhost:8080/v3/api-docs
H2 Console	http://localhost:8080/h2-console (JDBC URL : jdbc:h2:mem:testdb)
GraphQL	http://localhost:8080/graphql (UI : /graphiql ou /playground)

Endpoints REST (exemples)
Méthode	Endpoint	Description
GET	/api/comptes	Lister tous les comptes
GET	/api/comptes/{id}	Récupérer un compte par id
POST	/api/comptes	Créer un compte (CompteDTO)
PUT	/api/comptes/{id}	Mettre à jour un compte
DELETE	/api/comptes/{id}	Supprimer un compte

Exemple POST (JSON)

json
Copier le code
{
  "titulaire": "Alice Dupont",
  "solde": 1500.0
}
GraphQL — Exemples
Query — lister les comptes

graphql
Copier le code
query {
  comptes {
    id
    titulaire
    solde
  }
}
Query — récupérer un compte par id

graphql
Copier le code
query {
  compteById(id: 1) {
    id
    titulaire
    solde
  }
}
Mutation — créer un compte

graphql
Copier le code
mutation {
  createCompte(input: {titulaire: "Bob", solde: 200.0}) {
    id
    titulaire
    solde
  }
}
Spring Data REST & Projections
Repository exposé automatiquement : http://localhost:8080/comptes

Projection CompteProjection (summary) pour limiter les champs exposés :

bash
Copier le code
GET http://localhost:8080/comptes?projection=summary
DTOs & Mappers
DTO : CompteDTO pour exposer une version légère de l’entité.

Mapper manuel : CompteMapper pour transformer Compte <-> CompteDTO.

Pourquoi utiliser des DTOs ?

Séparer modèle de persistance et API publique

Faciliter la validation et la transformation des données

Permettre projections, versioning et sécurité

Tests
Repository : CompteRepositoryTest.java

Integration Controller : CompteControllerIntegrationTest.java

Dépendances clés (extrait pom.xml)
Fonctionnalité	Maven coordinate
Spring Web	spring-boot-starter-web
Spring Data JPA	spring-boot-starter-data-jpa
Spring Data REST	spring-boot-starter-data-rest
H2 Database	com.h2database:h2
Lombok	org.projectlombok:lombok
Swagger/OpenAPI	springdoc-openapi-starter-webmvc-ui
GraphQL	spring-boot-starter-graphql