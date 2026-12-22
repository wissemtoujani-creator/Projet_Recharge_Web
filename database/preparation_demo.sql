-- Remet la base dans l'etat de depart de la demonstration.
-- ATTENTION : supprime toutes les reservations existantes.
SET NAMES utf8mb4;
USE recharge_db;

DELETE FROM RESERVATION WHERE idReservation > 0;
DELETE FROM VEHICULE WHERE immat = '230TUN4321';

UPDATE BORNE SET etat = 'Fonctionnel' WHERE idBorne IN ('B001', 'B002', 'B003', 'B005');
UPDATE BORNE SET etat = 'Maintenance' WHERE idBorne = 'B004';
UPDATE BORNE SET etat = 'Panne' WHERE idBorne = 'B006';

-- Une reservation en cours, une a venir et deux terminees
INSERT INTO RESERVATION (idBorne, immat, dateheuredebut, dateheurefin) VALUES
    ('B003', '200TUN1234', NOW() - INTERVAL 1 HOUR, NOW() + INTERVAL 2 HOUR),
    ('B005', '215TUN5678', CURDATE() + INTERVAL 38 HOUR, CURDATE() + INTERVAL 40 HOUR),
    ('B002', '200TUN1234', CURDATE() - INTERVAL 38 HOUR, CURDATE() - INTERVAL 36 HOUR),
    ('B001', '215TUN5678', CURDATE() - INTERVAL 14 HOUR, CURDATE() - INTERVAL 13 HOUR);
