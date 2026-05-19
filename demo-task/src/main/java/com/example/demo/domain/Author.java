package com.example.demo.domain;

import java.time.LocalDate;

public record Author(Long id, String name, LocalDate birthDate) {
}
