-- Create database
CREATE DATABASE IF NOT EXISTS transportdb;
USE transportdb;

-- Create cargaison table
CREATE TABLE IF NOT EXISTS cargaison (
    id INT PRIMARY KEY,
    type VARCHAR(20) NOT NULL,
    distance DOUBLE NOT NULL
);

-- Create marchandise table
CREATE TABLE IF NOT EXISTS marchandise (
    id INT PRIMARY KEY,
    poids DOUBLE NOT NULL,
    volume DOUBLE NOT NULL,
    idCargaison INT,
    FOREIGN KEY (idCargaison) REFERENCES cargaison(id) ON DELETE CASCADE
);