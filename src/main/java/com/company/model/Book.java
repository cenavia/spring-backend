package com.company.model;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;

@Entity
@Table(name = "books")
public class Book {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotNull(message = "El título no puede ser nulo")
    @Size(min = 1, max = 255, message = "El título debe tener entre 1 y 255 caracteres")
    @Column(nullable = false)
    private String title;
    
    @NotNull(message = "El autor no puede ser nulo")
    @Size(min = 1, max = 255, message = "El autor debe tener entre 1 y 255 caracteres")
    @Column(nullable = false)
    private String author;

    @NotNull(message = "El ISBN no puede ser nulo")
    @Size(min = 10, max = 13, message = "El ISBN debe tener entre 10 y 13 caracteres")
    @Column(nullable = false, unique = true)
    private String isbn;

    @NotNull(message = "El año de publicación no puede ser nulo")
    @Positive(message = "El año de publicación debe ser un número positivo")
    @Column(nullable = false)
    private Integer publishedYear;

    @NotNull(message = "El precio no puede ser nulo")
    @Positive(message = "El precio debe ser un número positivo")
    @Column(nullable = false)
    private Double price;   

    // Constructors
    public Book() {}
    public Book(String title, String author, String isbn, Integer publishedYear, Double price) {
        this.title = title;
        this.author = author;
        this.isbn = isbn;
        this.publishedYear = publishedYear;
        this.price = price;
    }

    // Getters and Setters
    public Long getId() {
        return id;
    }   

    public void setId(Long id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }
    public String getAuthor() {
        return author;
    }
    public void setAuthor(String author) {
        this.author = author;
    }
    public String getIsbn() {
        return isbn;    
    }

    public void setIsbn(String isbn) {
        this.isbn = isbn;
    }
    public Integer getPublishedYear() {
        return publishedYear;
    }
    public void setPublishedYear(Integer publishedYear) {
        this.publishedYear = publishedYear;
    }
    public Double getPrice() {
        return price;
    }

    public void setPrice(Double price) {
        this.price = price;
    }

}

