# RechargeTN : réservation de bornes de recharge

Application web JEE qui permet à un propriétaire de véhicule électrique ou hybride de réserver à l'avance une borne dans une station-service. Le responsable de la station suit et gère les réservations.

Projet JEE 2027, déployé sur WildFly avec une base MySQL.

![Page d'accueil](docs/captures/accueil.png)

## Fonctionnalités

**Propriétaire de véhicule**
- Ajouter son véhicule, ce qui sert d'inscription
- Chercher les bornes disponibles sur un créneau et réserver
- Consulter ses réservations, modifier la date ou la borne

**Responsable de la station**
- Voir toutes les réservations et les filtrer par borne, statut, propriétaire ou immatriculation
- Repérer les réservations dont la borne est en panne ou en maintenance
- Annuler une réservation
- Gérer les bornes et les catégories

| Réserver une borne | Espace du responsable |
|---|---|
| ![Bornes disponibles](docs/captures/reserver.png) | ![Espace du responsable](docs/captures/responsable.png) |

## Règle de disponibilité

Une borne est réservable si elle est à l'état `Fonctionnel` et si aucune réservation ne chevauche le créneau demandé. Par exemple, une borne réservée de 10 h à 12 h est refusée de 10 h 30 à 12 h 30, mais acceptée de 12 h à 13 h.

Le contrôle est fait à la recherche, puis à nouveau à l'enregistrement. La ligne de la borne est alors verrouillée (`PESSIMISTIC_WRITE`), pour que deux demandes simultanées ne donnent qu'une seule réservation. Le code est dans [`LocalReservationImpl.java`](src/main/java/com/enit/service/LocalReservationImpl.java).

![Réservation refusée](docs/captures/refus.png)

## Technologies

| Élément | Version utilisée |
|---|---|
| Java | JDK 21, niveau de compilation 16 |
| Serveur | WildFly 42.0.0.Final |
| Web | Jakarta Servlet, JSP, JSTL |
| Métier | EJB `@Stateless` |
| Persistance | JPA, avec Hibernate fourni par WildFly |
| Base de données | MySQL 8.0 |
| IDE | Eclipse for Enterprise Java, avec JBoss Tools |

Le projet n'utilise ni Maven ni framework : les bibliothèques sont fournies par WildFly.

## Architecture

```
Navigateur → Servlet (controller) → EJB (service) → JPA (entities) → MySQL
                      ↓
                 JSP + JSTL
```

```
├── database/
│   ├── recharge_db.sql          Création de la base et données de test
│   └── preparation_demo.sql     Remise à zéro avant une démonstration
├── docs/captures/               Images de ce README
└── src/main/
    ├── java/
    │   ├── META-INF/persistence.xml
    │   └── com/enit/
    │       ├── controller/      Servlets et filtre d'accès
    │       ├── entities/        Entités JPA
    │       └── service/         Interfaces @Local et EJB
    └── webapp/
        ├── index.jsp            Page d'accueil
        ├── css/ et images/
        └── WEB-INF/
            ├── recharge-ds.xml.example
            ├── web.xml
            └── vues/            Pages JSP
```

## Base de données

```
VEHICULE    (immat, proprietaire, marque, capacite)
CATEGORIE   (num, type, puissance, prix_kwh)
BORNE       (idBorne, etat, num#)
RESERVATION (idReservation, idBorne#, immat#, dateheuredebut, dateheurefin)
```

`idReservation` est une clé technique ajoutée au schéma du sujet : JPA exige une clé primaire et ne permet pas de la modifier, alors que la date d'une réservation doit pouvoir changer.

## Installation

**Prérequis :** JDK 21, WildFly, MySQL 8 et Eclipse avec JBoss Tools. Le driver MySQL doit être enregistré dans WildFly sous le nom `mysql`.

1. Cloner le dépôt :
   ```
   git clone https://github.com/wissemtoujani-creator/Projet_Recharge_Web.git
   ```
2. Exécuter `database/recharge_db.sql` dans MySQL.
3. Dans `src/main/webapp/WEB-INF`, copier `recharge-ds.xml.example` sous le nom `recharge-ds.xml`, puis remplacer `CHANGE_ME` par le mot de passe MySQL local.
4. Dans Eclipse : *File → Import → Existing Projects into Workspace*.
5. Si Eclipse signale un JRE ou un serveur introuvable, les choisir dans *Build Path → Configure Build Path*. Le projet attend un serveur nommé `WildFly 27.0 Runtime` et un JDK nommé `jdk21.0.13_1`.
6. Clic droit sur le projet, *Run As → Run on Server*, puis ouvrir <http://localhost:8080/Projet_Recharge_Web/>.

## Comptes de test

| Rôle | Identification |
|---|---|
| Client | `Ali Ben Salah` / `200TUN1234` |
| Client | `Sarra Trabelsi` / `215TUN5678` |
| Responsable | `responsable` / `responsable123` |

Le compte du responsable est défini dans `web.xml`. Il est prévu pour la démonstration et doit être changé pour tout autre usage.

`database/preparation_demo.sql` remet la base dans un état de départ connu. **Il supprime toutes les réservations.**

## Limites connues

- Le client se connecte avec son nom et son immatriculation, sans mot de passe, car le schéma imposé ne prévoit pas de table d'utilisateurs.
- Un propriétaire ne peut enregistrer qu'un seul véhicule, car `proprietaire` est unique.
- Une annulation supprime la réservation : il n'y a pas d'historique.
