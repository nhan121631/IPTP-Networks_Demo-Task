package com.example.demo.infrastructure.persistence;

import org.mapstruct.Mapper;

import com.example.demo.domain.Book;

@Mapper(componentModel = "spring", uses = AuthorMapper.class)
interface BookMapper {

    // @Named("authorToSet")
    // default Set<Author> authorToSet(AuthorEntity entity) {
    // return entity == null ? Set.of() : Set.of(mapAuthor(entity));
    // }

    // @Named("firstAuthor")
    // default AuthorEntity firstAuthor(Set<Author> authors) {
    // return authors.stream().findFirst().map(this::mapAuthor).orElse(null);
    // }

    // Set<Author> mapAuthors(Set<AuthorEntity> entities);

    // Set<AuthorEntity> mapAuthorEntities(Set<Author> authors);

    Book toDomain(BookEntity entity);

    BookEntity toEntity(Book book);
}
