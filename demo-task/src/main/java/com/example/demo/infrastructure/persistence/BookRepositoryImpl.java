package com.example.demo.infrastructure.persistence;

import com.example.demo.domain.Book;
import com.example.demo.domain.BookRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
class BookRepositoryImpl implements BookRepository {

	private final BookJpaRepository jpa;

	private final BookMapper mapper;

	BookRepositoryImpl(BookJpaRepository jpa, BookMapper mapper) {
		this.jpa = jpa;
		this.mapper = mapper;
	}

	@Override
	public Book save(Book book) {
		return mapper.toDomain(jpa.save(mapper.toEntity(book)));
	}

	@Override
	public Optional<Book> findById(Long id) {
		return jpa.findById(id).map(mapper::toDomain);
	}

	@Override
	public List<Book> findAll() {
		return jpa.findAll().stream().map(mapper::toDomain).toList();
	}

	@Override
	public List<Book> findByAuthorId(Long authorId) {
		return jpa.findByAuthorId(authorId).stream().map(mapper::toDomain).toList();
	}

}
