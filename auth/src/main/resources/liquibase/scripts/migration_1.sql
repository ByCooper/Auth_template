-- liquibase formatted sql

--changeset akupriyanov:1

CREATE TABLE userauth
(
    id BIGINT PRIMARY KEY,
    email VARCHAR(100),
    password VARCHAR(30),
    role VARCHAR(10)
    PRIMARY KEY(id)
);