package com.example.demo;

import com.example.demo.domain.Author;
import com.example.demo.domain.Book;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.util.Set;

import static org.assertj.core.api.Assertions.assertThat;

class BookTest {

	@Test
	void recordEqualityUsesAllFields() {
		var author = new Author(1L, "Tolkien", null);
		var b1 = new Book(1L, "The Hobbit", LocalDate.of(1937, 9, 21), Set.of(author));
		var b2 = new Book(1L, "The Hobbit", LocalDate.of(1937, 9, 21), Set.of(author));
		assertThat(b1).isEqualTo(b2);
		assertThat(b1.authors()).containsOnly(author);
	}

}
