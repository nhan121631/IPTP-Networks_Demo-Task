--liquibase formatted sql

--changeset test:0001

INSERT INTO author (name, birth_date)
VALUES ('Joshua Bloch', '1961-08-28');

INSERT INTO author (name, birth_date)
VALUES ('Brian Goetz', '1969-01-01');

INSERT INTO author (name, birth_date)
VALUES ('Craig Walls', NULL);

INSERT INTO book (title, publication_date)
VALUES ('Effective Java', '2001-06-01');

INSERT INTO book (title, publication_date)
VALUES ('Java Concurrency in Practice', '2006-05-19');

INSERT INTO book (title, publication_date)
VALUES ('Spring in Action', '2004-09-01');

INSERT INTO book (title, publication_date)
VALUES ('Spring Boot in Action', '2015-12-01');

INSERT INTO book_author (book_id, author_id)
SELECT b.id, a.id
FROM book b
JOIN author a ON a.name = 'Joshua Bloch'
WHERE b.title = 'Effective Java';

INSERT INTO book_author (book_id, author_id)
SELECT b.id, a.id
FROM book b
JOIN author a ON a.name = 'Brian Goetz'
WHERE b.title = 'Java Concurrency in Practice';

INSERT INTO book_author (book_id, author_id)
SELECT b.id, a.id
FROM book b
JOIN author a ON a.name = 'Craig Walls'
WHERE b.title = 'Spring in Action';

INSERT INTO book_author (book_id, author_id)
SELECT b.id, a.id
FROM book b
JOIN author a ON a.name = 'Craig Walls'
WHERE b.title = 'Spring Boot in Action';