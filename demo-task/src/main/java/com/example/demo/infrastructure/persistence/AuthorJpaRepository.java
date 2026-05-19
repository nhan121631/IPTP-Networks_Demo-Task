package com.example.demo.infrastructure.persistence;

import org.springframework.data.jpa.repository.JpaRepository;

interface AuthorJpaRepository extends JpaRepository<AuthorEntity, Long> {

}
