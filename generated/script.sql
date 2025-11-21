-- Script SQL gÃ©nÃ©rÃ© automatiquement pour PostgreSQL
-- Schema: Commerciale
-- Utilisateur: commerciale_user
-- Mot de passe: pAssw@rd

-- CrÃ©ation de l'utilisateur
DROP USER IF EXISTS commerciale_user;
CREATE USER commerciale_user WITH PASSWORD 'pAssw@rd';

-- Attribution des droits (connect et resource)
GRANT CONNECT ON DATABASE commerciale TO commerciale_user;
GRANT ALL PRIVILEGES ON ALL TABLES IN SCHEMA public TO commerciale_user;
GRANT ALL PRIVILEGES ON ALL SEQUENCES IN SCHEMA public TO commerciale_user;

-- Suppression des tables
DROP TABLE IF EXISTS Client CASCADE;
DROP TABLE IF EXISTS Contact CASCADE;

-- CrÃ©ation des tables
CREATE TABLE Client (
    code INTEGER NOT NULL,
    nom VARCHAR(255) NOT NULL,
    CONSTRAINT pk_Client PRIMARY KEY (code)
);

CREATE TABLE Contact (
    num INTEGER NOT NULL,
    adresse VARCHAR(255) NOT NULL,
    code INTEGER NOT NULL,
    tel VARCHAR(255) NOT NULL,
    CONSTRAINT pk_Contact PRIMARY KEY (num)
);

-- Contraintes de clÃ©s Ã©trangÃ¨res
ALTER TABLE Contact ADD CONSTRAINT fk_Contact_code FOREIGN KEY (code) REFERENCES Client(code);
