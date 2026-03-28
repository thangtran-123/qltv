package com.example.dao.impl;

import com.example.dao.BookDAO;
import com.example.entity.Book;
import com.example.entity.PhieuMuon;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction;

import java.util.List;

public class BookDAOImpl implements BookDAO {

    private EntityManager em;

    public BookDAOImpl(EntityManager em) {
        this.em = em;
    }

    @Override
    public void save(Book book) {
        EntityTransaction tx = em.getTransaction();
        try {
            tx.begin();
            em.persist(book);
            tx.commit();
        } catch (Exception e) {
            if (tx.isActive()) tx.rollback();
            throw e;
        }
    }

    @Override
    public void update(Book book) {
        EntityTransaction tx = em.getTransaction();
        try {
            tx.begin();
            em.merge(book);
            tx.commit();
        } catch (Exception e) {
            if (tx.isActive()) tx.rollback();
            throw e;
        }
    }

    @Override
    public void delete(Long id) {
        EntityTransaction tx = em.getTransaction();
        try {
            tx.begin();
            Book book = em.find(Book.class, id);
            if (book != null) {
                em.remove(book);
            }
            tx.commit();
        } catch (Exception e) {
            if (tx.isActive()) tx.rollback();
            throw e;
        }
    }

    @Override
    public List<Book> findAll() {
        return em.createQuery("SELECT b FROM Book b", Book.class)
                .getResultList();
    }

    @Override
    public Book findById(Long id) {
        return em.find(Book.class, id);
    }

    @Override
    public Book findByCode(String code) {
        List<Book> list = em.createQuery(
                        "SELECT b FROM Book b WHERE b.bookCode = :code",
                        Book.class
                )
                .setParameter("code", code)
                .getResultList();

        return list.isEmpty() ? null : list.get(0);
    }

    @Override
    public List<Book> findByPhieuMuonId(Long phieuMuonId) {
        return em.createQuery(
                        "SELECT b FROM PhieuMuon p JOIN p.books b WHERE p.id = :id",
                        Book.class
                )
                .setParameter("id", phieuMuonId)
                .getResultList();
    }

    @Override
    public List<Book> findNotInPhieuMuon(Long phieuMuonId) {
        return em.createQuery("""
                SELECT b FROM Book b
                WHERE b.id NOT IN (
                    SELECT bk.id FROM PhieuMuon p JOIN p.books bk WHERE p.id = :id
                )
                """, Book.class)
                .setParameter("id", phieuMuonId)
                .getResultList();
    }

    @Override
    public void addBookToPhieuMuon(Long phieuMuonId, Long bookId) {
        EntityTransaction tx = em.getTransaction();
        try {
            tx.begin();

            PhieuMuon pm = em.find(PhieuMuon.class, phieuMuonId);
            Book book = em.find(Book.class, bookId);

            if (pm == null) throw new RuntimeException("Không tìm thấy phiếu mượn");
            if (book == null) throw new RuntimeException("Không tìm thấy sách");

            if (!pm.getBooks().contains(book)) {
                pm.getBooks().add(book);
            }

            em.merge(pm);
            tx.commit();
        } catch (Exception e) {
            if (tx.isActive()) tx.rollback();
            throw e;
        }
    }

    @Override
    public void removeBookFromPhieuMuon(Long phieuMuonId, Long bookId) {
        EntityTransaction tx = em.getTransaction();
        try {
            tx.begin();

            PhieuMuon pm = em.find(PhieuMuon.class, phieuMuonId);
            Book book = em.find(Book.class, bookId);

            if (pm == null || book == null) {
                throw new RuntimeException("Không tìm thấy dữ liệu");
            }

            pm.getBooks().remove(book);
            em.merge(pm);

            tx.commit();
        } catch (Exception e) {
            if (tx.isActive()) tx.rollback();
            throw e;
        }
    }
}