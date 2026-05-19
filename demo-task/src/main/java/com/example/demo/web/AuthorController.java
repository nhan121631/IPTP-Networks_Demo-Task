package com.example.demo.web;

import com.example.demo.domain.Author;
import com.example.demo.domain.AuthorRepository;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/authors")
class AuthorController {

	private final AuthorRepository authors;

	AuthorController(AuthorRepository authors) {
		this.authors = authors;
	}

	@GetMapping
	List<Author> findAll() {
		return authors.findAll();
	}

	@GetMapping("/{id}")
	ResponseEntity<Author> findById(@PathVariable Long id) {
		return authors.findById(id).map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
	}

	@PostMapping
	@ResponseStatus(HttpStatus.CREATED)
	Author create(@RequestBody Author author) {
		return authors.save(author);
	}

}
