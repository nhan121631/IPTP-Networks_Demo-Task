--liquibase formatted sql

--changeset init:0002

CREATE TABLE book_author (
    book_id   BIGINT NOT NULL,
    author_id BIGINT NOT NULL,
    PRIMARY KEY (book_id, author_id)
);

ALTER TABLE book_author
    ADD CONSTRAINT fk_book_author_book
    FOREIGN KEY (book_id)
    REFERENCES book (id);

ALTER TABLE book_author
    ADD CONSTRAINT fk_book_author_author
    FOREIGN KEY (author_id)
    REFERENCES author (id);

INSERT INTO book_author (book_id, author_id)
SELECT id, author_id
FROM book
WHERE author_id IS NOT NULL;

ALTER TABLE book
DROP CONSTRAINT fk_book_author;

ALTER TABLE book
DROP COLUMN author_id;