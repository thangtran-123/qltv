package com.example.entity;

import jakarta.persistence.*;
import java.util.List;

@Entity
@Table(name = "books")
public class Book {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "book_code", nullable = false, unique = true)
    private String bookCode;

    @Column(name = "name", nullable = false)
    private String name;

    @Column(name = "author", nullable = false)
    private String author;

    @ManyToMany(mappedBy = "books")
    private List<PhieuMuon> phieuMuons;

    public Book() {}

    public Book(Long id, String bookCode, String name, String author) {
        this.id = id;
        this.bookCode = bookCode;
        this.name = name;
        this.author = author;
    }

    public Long getId() {
        return id;
    }

    public String getBookCode() {
        return bookCode;
    }

    public String getName() {
        return name;
    }

    public String getAuthor() {
        return author;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setBookCode(String bookCode) {
        this.bookCode = bookCode;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setAuthor(String author) {
        this.author = author;
    }
}