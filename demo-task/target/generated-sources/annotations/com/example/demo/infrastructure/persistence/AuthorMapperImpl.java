package com.example.demo.infrastructure.persistence;

import com.example.demo.domain.Author;
import java.time.LocalDate;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2026-05-19T10:44:12+0700",
    comments = "version: 1.6.3, compiler: Eclipse JDT (IDE) 3.46.0.v20260407-0427, environment: Java 21.0.10 (Eclipse Adoptium)"
)
@Component
class AuthorMapperImpl implements AuthorMapper {

    @Override
    public Author toDomain(AuthorEntity entity) {
        if ( entity == null ) {
            return null;
        }

        Long id = null;
        String name = null;
        LocalDate birthDate = null;

        id = entity.getId();
        name = entity.getName();
        birthDate = entity.getBirthDate();

        Author author = new Author( id, name, birthDate );

        return author;
    }

    @Override
    public AuthorEntity toEntity(Author author) {
        if ( author == null ) {
            return null;
        }

        AuthorEntity authorEntity = new AuthorEntity();

        authorEntity.setId( author.id() );
        authorEntity.setName( author.name() );
        authorEntity.setBirthDate( author.birthDate() );

        return authorEntity;
    }
}
