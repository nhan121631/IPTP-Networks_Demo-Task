package com.example.demo.domain;

import java.util.List;
import java.util.Optional;

public interface BookRepository {

	Book save(Book book);

	Optional<Book> findById(Long id);

	List<Book> findAll();

	List<Book> findByAuthorId(Long authorId);

}
