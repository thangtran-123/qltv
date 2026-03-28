package com.example.service;

import com.example.dao.BookDAO;
import com.example.dto.BookDTO;
import com.example.entity.Book;

import java.util.List;
import java.util.stream.Collectors;

public class BookService {

    private final BookDAO dao;

    public BookService(BookDAO dao) {
        this.dao = dao;
    }

    public void add(BookDTO dto) {
        if (dto.getBookCode() == null || dto.getBookCode().isEmpty()) {
            throw new RuntimeException("Mã sách không được để trống");
        }

        if (dao.findByCode(dto.getBookCode()) != null) {
            throw new RuntimeException("Mã sách đã tồn tại");
        }

        Book book = new Book();
        book.setBookCode(dto.getBookCode());
        book.setName(dto.getName());
        book.setAuthor(dto.getAuthor());

        dao.save(book);
    }

    public void update(BookDTO dto) {
        Book book = dao.findById(dto.getId());
        if (book == null) {
            throw new RuntimeException("Không tìm thấy sách");
        }

        book.setBookCode(dto.getBookCode());
        book.setName(dto.getName());
        book.setAuthor(dto.getAuthor());

        dao.update(book);
    }

    public void delete(Long id) {
        dao.delete(id);
    }

    public List<BookDTO> getAll() {
        return dao.findAll().stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }

    public BookDTO findById(Long id) {
        Book b = dao.findById(id);
        return b == null ? null : toDTO(b);
    }

    public List<BookDTO> getByPhieuMuonId(Long phieuMuonId) {
        return dao.findByPhieuMuonId(phieuMuonId)
                .stream()
                .map(this::toDTO)
                .toList();
    }

    public List<BookDTO> getNotInPhieuMuon(Long phieuMuonId) {
        return dao.findNotInPhieuMuon(phieuMuonId)
                .stream()
                .map(this::toDTO)
                .toList();
    }

    public void addBookToPhieuMuon(Long phieuMuonId, Long bookId) {
        dao.addBookToPhieuMuon(phieuMuonId, bookId);
    }

    public void removeBookFromPhieuMuon(Long phieuMuonId, Long bookId) {
        dao.removeBookFromPhieuMuon(phieuMuonId, bookId);
    }

    public BookDTO findByCode(String code) {
        Book b = dao.findByCode(code);
        return b == null ? null : toDTO(b);
    }

    private BookDTO toDTO(Book b) {
        return new BookDTO(
                b.getId(),
                b.getBookCode(),
                b.getName(),
                b.getAuthor()
        );
    }
}