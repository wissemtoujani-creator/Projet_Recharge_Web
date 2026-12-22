-- Base de donnees de la station de recharge (MySQL 8)
-- Le script peut etre relance sans perdre les donnees existantes.
SET NAMES utf8mb4;
CREATE DATABASE IF NOT EXISTS recharge_db CHARACTER SET utf8mb4;
USE recharge_db;

CREATE TABLE IF NOT EXISTS VEHICULE (
    immat        VARCHAR(10) NOT NULL,
    proprietaire VARCHAR(20) NOT NULL,
    marque       VARCHAR(15) NOT NULL,
    capacite     INT         NOT NULL,
    CONSTRAINT pk_vehicule PRIMARY KEY (immat),
    CONSTRAINT uk_vehicule_proprietaire UNIQUE (proprietaire)
);

CREATE TABLE IF NOT EXISTS CATEGORIE (
    num       INT           NOT NULL AUTO_INCREMENT,
    type      VARCHAR(20)   NOT NULL,
    puissance INT           NOT NULL,
    prix_kwh  DECIMAL(4, 3) NOT NULL,
    CONSTRAINT pk_categorie PRIMARY KEY (num),
    CONSTRAINT ck_categorie_type CHECK (type IN ('normale', 'rapide', 'ultrarapide', 'supercharge')),
    CONSTRAINT ck_categorie_puissance CHECK (puissance IN (22, 50, 150, 250))
);

CREATE TABLE IF NOT EXISTS BORNE (
    idBorne CHAR(4)     NOT NULL,
    etat    VARCHAR(20) NOT NULL,
    num     INT         NOT NULL,
    CONSTRAINT pk_borne PRIMARY KEY (idBorne),
    CONSTRAINT fk_borne_categorie FOREIGN KEY (num) REFERENCES CATEGORIE (num),
    CONSTRAINT ck_borne_etat CHECK (etat IN ('Fonctionnel', 'Maintenance', 'Panne'))
);

-- idReservation : cle technique ajoutee, le sujet n'indique pas de cle primaire.
CREATE TABLE IF NOT EXISTS RESERVATION (
    idReservation  INT         NOT NULL AUTO_INCREMENT,
    idBorne        CHAR(4)     NOT NULL,
    immat          VARCHAR(10) NOT NULL,
    dateheuredebut DATETIME    NOT NULL,
    dateheurefin   DATETIME    NOT NULL,
    CONSTRAINT pk_reservation PRIMARY KEY (idReservation),
    CONSTRAINT fk_reservation_borne FOREIGN KEY (idBorne) REFERENCES BORNE (idBorne),
    CONSTRAINT fk_reservation_vehicule FOREIGN KEY (immat) REFERENCES VEHICULE (immat),
    CONSTRAINT ck_reservation_dates CHECK (dateheurefin > dateheuredebut)
);

-- Donnees de test
INSERT IGNORE INTO CATEGORIE (num, type, puissance, prix_kwh) VALUES
    (1, 'normale', 22, 0.250),
    (2, 'rapide', 50, 0.400),
    (3, 'ultrarapide', 150, 0.550),
    (4, 'supercharge', 250, 0.700);

INSERT IGNORE INTO BORNE (idBorne, etat, num) VALUES
    ('B001', 'Fonctionnel', 1),
    ('B002', 'Fonctionnel', 1),
    ('B003', 'Fonctionnel', 2),
    ('B004', 'Maintenance', 2),
    ('B005', 'Fonctionnel', 3),
    ('B006', 'Panne', 4);

INSERT IGNORE INTO VEHICULE (immat, proprietaire, marque, capacite) VALUES
    ('200TUN1234', 'Ali Ben Salah', 'Tesla', 75),
    ('215TUN5678', 'Sarra Trabelsi', 'Renault', 52);
