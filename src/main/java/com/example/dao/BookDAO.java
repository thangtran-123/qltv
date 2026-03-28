package com.example.dao;

import com.example.entity.Book;
import java.util.List;

public interface BookDAO {

    void save(Book book);

    void update(Book book);

    void delete(Long id);

    List<Book> findAll();

    Book findById(Long id);

    Book findByCode(String code);

    List<Book> findByPhieuMuonId(Long phieuMuonId);

    List<Book> findNotInPhieuMuon(Long phieuMuonId);

    void addBookToPhieuMuon(Long phieuMuonId, Long bookId);

    void removeBookFromPhieuMuon(Long phieuMuonId, Long bookId);
}