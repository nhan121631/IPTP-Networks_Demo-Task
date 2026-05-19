--liquibase formatted sql

--changeset init:0001
CREATE SEQUENCE author_id_seq;

CREATE TABLE author (
    id         BIGINT DEFAULT nextval('author_id_seq') PRIMARY KEY,
    name       VARCHAR(255) NOT NULL,
    birth_date DATE
);

CREATE SEQUENCE book_id_seq;

CREATE TABLE book (
    id               BIGINT DEFAULT nextval('book_id_seq') PRIMARY KEY,
    title            VARCHAR(255) NOT NULL,
    publication_date DATE,
    author_id        BIGINT NOT NULL,
    CONSTRAINT fk_book_author FOREIGN KEY (author_id) REFERENCES author (id)
);
