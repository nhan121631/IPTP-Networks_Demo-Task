package com.example.demo.web;

import com.example.demo.domain.Author;
import com.example.demo.domain.Book;
import com.example.demo.domain.BookRepository;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Set;

@RestController
@RequestMapping("/api/books")
class BookController {

	private final BookRepository books;

	BookController(BookRepository books) {
		this.books = books;
	}

	@GetMapping
	List<Book> findAll() {
		return books.findAll();
	}

	@GetMapping("/{id}")
	ResponseEntity<Book> findById(@PathVariable Long id) {
		return books.findById(id).map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
	}

	@GetMapping("/{id}/authors")
	ResponseEntity<Set<Author>> findAuthors(@PathVariable Long id) {
		return books.findById(id).map(b -> ResponseEntity.ok(b.authors())).orElse(ResponseEntity.notFound().build());
	}

	@PostMapping
	@ResponseStatus(HttpStatus.CREATED)
	Book create(@RequestBody Book book) {
		return books.save(book);
	}

}
