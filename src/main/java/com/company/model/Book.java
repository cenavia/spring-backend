package com.company.model;
import jakarta.persistence.*;

/* Crear una clase **Book** en el paquete `model` con los siguientes campos:

- **id** (Long, clave primaria, autogenerada)
- **title** (String, no nulo)
- **author** (String, no nulo)
- **isbn** (String, único, no nulo)
- **publishedYear** (Integer, no nulo)
- **price** (double, no nulo) */

@Entity
@Table(name = "books")
public class Book {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String title;
    
    @Column(nullable = false)
    private String author;

    @Column(nullable = false, unique = true)
    private String isbn;

    @Column(nullable = false)
    private Integer publishedYear;

    @Column(nullable = false)
    private double price;   

    // Constructors
    public Book() {}
    public Book(String title, String author, String isbn, Integer publishedYear, double price) {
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
    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

}

