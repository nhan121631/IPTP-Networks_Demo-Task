package com.example.demo.repository;

import static org.assertj.core.api.Assertions.assertThat;

import java.time.LocalDate;
import java.util.Set;
import java.util.TimeZone;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;

import com.example.demo.domain.Author;
import com.example.demo.domain.AuthorRepository;
import com.example.demo.domain.Book;
import com.example.demo.domain.BookRepository;

/**
 * Task tests — these must pass when you are done.
 *
 * Your task: add a Liquibase migration that replaces the current one-to-many
 * schema with
 * a many-to-many join table, so the app starts correctly under
 * ddl-auto=validate (see
 * application.yml).
 *
 * When done, remove @Disabled and run: mvn test -Dtest=BookRepositoryTaskTest
 */
// @Disabled("Task")
@SpringBootTest
@Transactional
class BookRepositoryTaskTest {

	@Autowired
	BookRepository bookRepository;

	@Autowired
	AuthorRepository authorRepository;
	static {
		TimeZone.setDefault(TimeZone.getTimeZone("UTC"));
	}

	@Test
	void bookCanHaveMultipleAuthors() {
		var goetz = authorRepository.save(new Author(null, "Brian Goetz", LocalDate.of(1969, 1, 1)));
		var bloch = authorRepository.save(new Author(null, "Joshua Bloch", LocalDate.of(1961, 8, 28)));

		var book = bookRepository.save(new Book(null, "Java Concurrency in Practice",
				LocalDate.of(2006, 5, 19), Set.of(goetz, bloch)));

		assertThat(bookRepository.findById(book.id()).orElseThrow().authors())
				.extracting(Author::name)
				.containsExactlyInAnyOrder("Brian Goetz", "Joshua Bloch");
	}

	@Test
	void authorCanHaveMultipleBooks() {
		var walls = authorRepository.save(new Author(null, "Craig Walls", null));
		bookRepository.save(new Book(null, "Spring in Action", LocalDate.of(2004, 9, 1), Set.of(walls)));
		bookRepository.save(new Book(null, "Spring Boot in Action", LocalDate.of(2015, 12, 1), Set.of(walls)));

		assertThat(bookRepository.findByAuthorId(walls.id()))
				.extracting(Book::title)
				.containsExactlyInAnyOrder("Spring in Action", "Spring Boot in Action");
	}

}
