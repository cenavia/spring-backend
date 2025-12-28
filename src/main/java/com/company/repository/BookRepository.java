package com.company.repository;

import com.company.model.Book;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface BookRepository extends JpaRepository<Book, Long> {
    
    /**
     * Busca un libro por su ISBN único
     * @param isbn el ISBN del libro
     * @return Optional conteniendo el libro si existe
     */
    Optional<Book> findByIsbn(String isbn);
}
