CREATE DATABASE IF NOT EXISTS loja_db
  CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;

USE loja_db;

CREATE TABLE IF NOT EXISTS cliente (
    id        INT AUTO_INCREMENT PRIMARY KEY,
    nome      VARCHAR(100) NOT NULL,
    email     VARCHAR(100) NOT NULL UNIQUE,
    telefone  VARCHAR(20)
);
