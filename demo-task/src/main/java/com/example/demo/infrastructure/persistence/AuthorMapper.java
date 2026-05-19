package com.example.demo.infrastructure.persistence;

import com.example.demo.domain.Author;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
interface AuthorMapper {

	Author toDomain(AuthorEntity entity);

	AuthorEntity toEntity(Author author);

}
