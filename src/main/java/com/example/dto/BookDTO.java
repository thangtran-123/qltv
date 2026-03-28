package com.example.dto;

public class BookDTO {

    private Long id;
    private String bookCode;
    private String name;
    private String author;

    public BookDTO() {}

    public BookDTO(Long id, String bookCode, String name, String author) {
        this.id = id;
        this.bookCode = bookCode;
        this.name = name;
        this.author = author;
    }

    // ===== Getter & Setter =====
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