package com.example.demo;

import com.example.demo.domain.Author;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;

import static org.assertj.core.api.Assertions.assertThat;

class AuthorTest {

	@Test
	void recordEqualityUsesAllFields() {
		var a1 = new Author(1L, "George Orwell", LocalDate.of(1903, 6, 25));
		var a2 = new Author(1L, "George Orwell", LocalDate.of(1903, 6, 25));
		assertThat(a1).isEqualTo(a2);
	}

}
