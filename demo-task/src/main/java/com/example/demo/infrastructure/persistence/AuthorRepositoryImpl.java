package com.example.demo.infrastructure.persistence;

import com.example.demo.domain.Author;
import com.example.demo.domain.AuthorRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
class AuthorRepositoryImpl implements AuthorRepository {

	private final AuthorJpaRepository jpa;

	private final AuthorMapper mapper;

	AuthorRepositoryImpl(AuthorJpaRepository jpa, AuthorMapper mapper) {
		this.jpa = jpa;
		this.mapper = mapper;
	}

	@Override
	public Author save(Author author) {
		return mapper.toDomain(jpa.save(mapper.toEntity(author)));
	}

	@Override
	public Optional<Author> findById(Long id) {
		return jpa.findById(id).map(mapper::toDomain);
	}

	@Override
	public List<Author> findAll() {
		return jpa.findAll().stream().map(mapper::toDomain).toList();
	}

}
