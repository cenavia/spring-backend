package com.company.service;

import com.company.model.Book;
import com.company.repository.BookRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class BookService {

    private final BookRepository bookRepository;

    public BookService(BookRepository bookRepository) {
        this.bookRepository = bookRepository;
    }

    /**
     * Crea un nuevo libro
     * @param book el libro a crear
     * @return el libro creado
     */
    public Book createBook(Book book) {
        return bookRepository.save(book);
    }

    /**
     * Obtiene un libro por su ID
     * @param id el ID del libro
     * @return Optional conteniendo el libro si existe
     */
    @Transactional(readOnly = true)
    public Optional<Book> getBookById(Long id) {
        return bookRepository.findById(id);
    }

    /**
     * Obtiene todos los libros
     * @return lista de todos los libros
     */
    @Transactional(readOnly = true)
    public List<Book> getAllBooks() {
        return bookRepository.findAll();
    }

    /**
     * Actualiza un libro existente
     * @param id el ID del libro a actualizar
     * @param book los nuevos datos del libro
     * @return Optional conteniendo el libro actualizado si existe
     */
    public Optional<Book> updateBook(Long id, Book book) {
        if (!bookRepository.existsById(id)) {
            return Optional.empty();
        }
        book.setId(id);
        return Optional.of(bookRepository.save(book));
    }

    /**
     * Elimina un libro por su ID
     * @param id el ID del libro a eliminar
     * @return true si el libro existía y fue eliminado, false en caso contrario
     */
    public boolean deleteBook(Long id) {
        if (!bookRepository.existsById(id)) {
            return false;
        }
        bookRepository.deleteById(id);
        return true;
    }

    /**
     * Busca un libro por su ISBN
     * @param isbn el ISBN del libro
     * @return Optional conteniendo el libro si existe
     */
    @Transactional(readOnly = true)
    public Optional<Book> findByIsbn(String isbn) {
        return bookRepository.findByIsbn(isbn);
    }
}
