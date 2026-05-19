package com.example.demo.infrastructure.persistence;

import com.example.demo.domain.Author;
import com.example.demo.domain.Book;
import java.time.LocalDate;
import java.util.LinkedHashSet;
import java.util.Set;
import javax.annotation.processing.Generated;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2026-05-19T10:44:11+0700",
    comments = "version: 1.6.3, compiler: Eclipse JDT (IDE) 3.46.0.v20260407-0427, environment: Java 21.0.10 (Eclipse Adoptium)"
)
@Component
class BookMapperImpl implements BookMapper {

    @Autowired
    private AuthorMapper authorMapper;

    @Override
    public Book toDomain(BookEntity entity) {
        if ( entity == null ) {
            return null;
        }

        Long id = null;
        String title = null;
        LocalDate publicationDate = null;
        Set<Author> authors = null;

        id = entity.getId();
        title = entity.getTitle();
        publicationDate = entity.getPublicationDate();
        authors = authorEntitySetToAuthorSet( entity.getAuthors() );

        Book book = new Book( id, title, publicationDate, authors );

        return book;
    }

    @Override
    public BookEntity toEntity(Book book) {
        if ( book == null ) {
            return null;
        }

        BookEntity bookEntity = new BookEntity();

        bookEntity.setId( book.id() );
        bookEntity.setTitle( book.title() );
        bookEntity.setPublicationDate( book.publicationDate() );
        bookEntity.setAuthors( authorSetToAuthorEntitySet( book.authors() ) );

        return bookEntity;
    }

    protected Set<Author> authorEntitySetToAuthorSet(Set<AuthorEntity> set) {
        if ( set == null ) {
            return null;
        }

        Set<Author> set1 = new LinkedHashSet<Author>( Math.max( (int) ( set.size() / .75f ) + 1, 16 ) );
        for ( AuthorEntity authorEntity : set ) {
            set1.add( authorMapper.toDomain( authorEntity ) );
        }

        return set1;
    }

    protected Set<AuthorEntity> authorSetToAuthorEntitySet(Set<Author> set) {
        if ( set == null ) {
            return null;
        }

        Set<AuthorEntity> set1 = new LinkedHashSet<AuthorEntity>( Math.max( (int) ( set.size() / .75f ) + 1, 16 ) );
        for ( Author author : set ) {
            set1.add( authorMapper.toEntity( author ) );
        }

        return set1;
    }
}
