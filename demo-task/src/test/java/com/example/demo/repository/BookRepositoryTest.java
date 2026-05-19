package com.example.demo.repository;

import com.example.demo.domain.Author;
import com.example.demo.domain.AuthorRepository;
import com.example.demo.domain.Book;
import com.example.demo.domain.BookRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.TimeZone;

/**
 * Baseline — verifies the current one-to-many schema against Liquibase-seeded
 * data.
 * Run these first to understand how the app behaves before making any changes.
 *
 * docker compose up -d
 * mvn test -Dtest=BookRepositoryTest
 */
@SpringBootTest
class BookRepositoryTest {

        @Autowired
        BookRepository bookRepository;
        @Autowired
        AuthorRepository authorRepository;

        static {
                TimeZone.setDefault(TimeZone.getTimeZone("UTC"));
        }

        @Test
        void bookBelongsToOneAuthor() {
                var effectiveJava = bookRepository.findAll().stream()
                                .filter(b -> b.title().equals("Effective Java"))
                                .findFirst().orElseThrow();

                assertThat(effectiveJava.authors())
                                .extracting(Author::name)
                                .containsExactly("Joshua Bloch");
        }

        @Test
        void authorHasMultipleBooks() {
                var walls = authorRepository.findAll().stream()
                                .filter(a -> a.name().equals("Craig Walls"))
                                .findFirst().orElseThrow();

                assertThat(bookRepository.findByAuthorId(walls.id()))
                                .extracting(Book::title)
                                .containsExactlyInAnyOrder("Spring in Action", "Spring Boot in Action");
        }
}
