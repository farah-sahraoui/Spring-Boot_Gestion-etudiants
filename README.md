# Projet Spring Boot – Application de Gestion des Étudiants


## Description du projet:

Ce projet consiste à développer une application de gestion des étudiants en utilisant le framework Spring Boot.
L’objectif principal est de mettre en place une API REST complète permettant de manipuler les données des étudiants à travers différentes opérations de gestion.

### L’application permet notamment de :

enregistrer de nouveaux étudiants,

consulter les étudiants enregistrés,

rechercher un étudiant spécifique,

modifier les informations existantes,

supprimer un étudiant de la base de données.

Ce projet a été réalisé dans le cadre d’un travail pratique visant à comprendre le développement d’applications backend avec Spring Boot, ainsi que l’intégration 
d’une base de données relationnelle.

## Objectifs du projet:

Les objectifs pédagogiques de ce projet sont les suivants :

Comprendre le fonctionnement du framework Spring Boot

Concevoir et exposer des APIs REST

Manipuler les données à l’aide de Spring Data JPA

Interagir avec une base de données MySQL

Utiliser Hibernate pour la gestion des entités

Documenter automatiquement l’API avec Swagger / OpenAPI

## Fonctionnalités réalisées:

L’application permet de réaliser les opérations suivantes :

Création d’un nouvel étudiant dans la base de données

Consultation de la liste complète des étudiants

Recherche d’un étudiant à partir de son identifiant

Modification des informations d’un étudiant

Suppression d’un étudiant existant

Comptage du nombre total d’étudiants enregistrés

Documentation automatique des APIs via Swagger

Ces fonctionnalités couvrent l’ensemble des opérations CRUD (Create, Read, Update, Delete).

## Démarrage de l’application:

Lors du lancement de l’application, plusieurs composants du système sont initialisés automatiquement.

Les logs de démarrage confirment notamment :

![WhatsApp Image 2026-03-10 at 20 13 08](https://github.com/user-attachments/assets/b1fa02c3-e45e-42cd-b1af-ddd6a1ee17e6)



![WhatsApp Image 2026-03-10 at 20 13 40](https://github.com/user-attachments/assets/2ee304f7-7c76-4afc-a9a6-66b8c7eccdad)


Initialisation du serveur Tomcat

Démarrage de l’application sur le port 8081

Établissement de la connexion avec la base de données MySQL

Initialisation du pool de connexions Hikari

Chargement et configuration de Hibernate

Détection automatique des repositories JPA

Ces éléments indiquent que l’application est correctement configurée et prête à recevoir des requêtes API.

## Données de test:

Afin de tester le bon fonctionnement de l’application, plusieurs étudiants ont été ajoutés dans la base de données.

![WhatsApp Image 2026-03-10 at 19 26 34](https://github.com/user-attachments/assets/4971bb00-5379-410a-8b9e-81cb029ca276)


![WhatsApp Image 2026-03-10 at 20 14 42](https://github.com/user-attachments/assets/7b1ac362-cdc4-4bb1-b1d5-35eefcbc1b2e)


Les informations stockées pour chaque étudiant comprennent :

-Identifiant

-Nom

-Prénom

-Date de naissance

-Adresse email

-Numéro de téléphone

![WhatsApp Image 2026-03-10 at 20 17 28](https://github.com/user-attachments/assets/ca5f398f-3023-4201-aeeb-b502ffe186cd)

<img width="453" height="126" alt="image" src="https://github.com/user-attachments/assets/e6a89162-1fb0-4af3-bd8f-00db610bd673" />



Ces données permettent de vérifier le fonctionnement des différentes opérations de consultation et de manipulation des étudiants.


## Documentation avec Swagger:

Une documentation interactive de l’API est disponible grâce à Swagger UI.

![WhatsApp Image 2026-03-10 at 20 21 37](https://github.com/user-attachments/assets/4f958cdb-bedb-4860-b655-8f138a568ea9)



Cette interface permet de :

visualiser tous les endpoints disponibles

tester les requêtes directement depuis le navigateur

observer les réponses JSON retournées par l’API

consulter les paramètres attendus pour chaque requête

Swagger facilite donc la compréhension et les tests de l’API sans avoir besoin d’outils externes.

### Captures d’écran:

affichage des données au format JSON:

interface Swagger présentant la documentation de l’API

tests des différentes opérations CRUD:
![WhatsApp Image 2026-03-10 at 20 23 42](https://github.com/user-attachments/assets/28288c5f-2522-4fa3-9a2a-0a0a74af0722)

![WhatsApp Image 2026-03-10 at 20 24 53](https://github.com/user-attachments/assets/43388886-3699-48af-aade-658f4a011121)

![WhatsApp Image 2026-03-10 at 20 25 53](https://github.com/user-attachments/assets/2c7babee-9890-4ae5-8ef3-7702d0323b64)

![WhatsApp Image 2026-03-10 at 20 26 39](https://github.com/user-attachments/assets/9189b488-c84e-4c58-b8dd-8a33351aec88)

![WhatsApp Image 2026-03-10 at 20 27 34](https://github.com/user-attachments/assets/0d90b6d5-3496-4731-a3bf-9ddbe21db65f)

![WhatsApp Image 2026-03-10 at 20 28 24](https://github.com/user-attachments/assets/77078bb1-9d09-4e2c-9104-19626c8ada86)

![WhatsApp Image 2026-03-10 at 20 40 25](https://github.com/user-attachments/assets/f9325c29-b4ff-40ae-9284-670561043ba4)


![WhatsApp Image 2026-03-10 at 20 40 52](https://github.com/user-attachments/assets/fbc138b0-0320-4f10-b9b9-c27eff116c79)



Ces captures permettent de démontrer le bon fonctionnement de l’application.

## Technologies utilisées:

Les technologies utilisées pour la réalisation de ce projet sont :

Java 17 : langage de programmation principal

Spring Boot : framework pour le développement rapide d’applications Java

Spring Data JPA : gestion de la persistance des données

Spring Web : création des APIs REST

MySQL : système de gestion de base de données relationnelle

Hibernate : ORM pour la gestion des entités et des requêtes SQL

Swagger / OpenAPI : documentation interactive des APIs

Maven : gestion des dépendances et du cycle de vie du projet

## Validation du projet:

Les tests effectués ont permis de vérifier que :

l’application démarre correctement sans erreurs

la connexion avec la base de données MySQL fonctionne

les étudiants sont correctement enregistrés dans la base

les endpoints REST répondent comme attendu

la documentation Swagger est générée automatiquement

les requêtes de création renvoient un statut Created

les requêtes de consultation renvoient un statut OK

Ces validations confirment le bon fonctionnement global de l’application.

## Conclusion:

Ce projet de gestion des étudiants illustre la mise en pratique des concepts fondamentaux du développement backend avec Spring Boot.

Il permet de comprendre comment :

concevoir une API REST complète

gérer la persistance des données avec JPA et Hibernate

connecter une application à une base de données MySQL

documenter automatiquement une API avec Swagger

tester les endpoints via des requêtes HTTP

Ce travail constitue une base solide pour le développement d’applications backend modernes, évolutives et bien structurées.
