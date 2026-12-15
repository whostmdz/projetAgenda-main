CREATE DATABASE IF NOT EXISTS db_agenda;
USE db_agenda;

CREATE TABLE IF NOT EXISTS taches (
    id INT AUTO_INCREMENT PRIMARY KEY,
    nom VARCHAR(100) NOT NULL,
    description TEXT,
    date_echeance DATE NOT NULL
);
