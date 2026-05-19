package com.example.demo.domain;

import java.time.LocalDate;
import java.util.Set;

public record Book(Long id, String title, LocalDate publicationDate, Set<Author> authors) {
}
