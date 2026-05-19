package com.example.demo.infrastructure.persistence;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import java.util.List;

interface BookJpaRepository extends JpaRepository<BookEntity, Long> {

	@Query("""
			    select b
			    from BookEntity b
			    join b.authors a
			    where a.id = :authorId
			""")
	List<BookEntity> findByAuthorId(Long authorId);

}
