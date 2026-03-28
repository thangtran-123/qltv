package com.example.dao.impl;

import com.example.dao.PhieuMuonDAO;
import com.example.entity.PhieuMuon;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction;

import java.util.List;

public class PhieuMuonDAOImpl implements PhieuMuonDAO {

    private EntityManager em;

    public PhieuMuonDAOImpl(EntityManager em) {
        this.em = em;
    }

    @Override
    public List<PhieuMuon> findAll() {
        return em.createQuery("FROM PhieuMuon", PhieuMuon.class).getResultList();
    }

    @Override
    public void save(PhieuMuon pm) {
        EntityTransaction tx = em.getTransaction();
        try {
            tx.begin();
            em.persist(pm);
            tx.commit();
        } catch (Exception e) {
            tx.rollback();
            throw e;
        }
    }

    @Override
    public void delete(Long id) {
        EntityTransaction tx = em.getTransaction();
        try {
            tx.begin();
            PhieuMuon pm = em.find(PhieuMuon.class, id);
            if (pm != null) em.remove(pm);
            tx.commit();
        } catch (Exception e) {
            tx.rollback();
            throw e;
        }
    }

    @Override
    public List<PhieuMuon> findByStudentId(Long studentId) {
        return em.createQuery(
                        "SELECT p FROM PhieuMuon p WHERE p.student.id = :sid ORDER BY p.ngayMuon ASC",
                        PhieuMuon.class
                )
                .setParameter("sid", studentId)
                .getResultList();
    }

    @Override
    public PhieuMuon findByMaPhieuMuon(String maPhieuMuon) {
        List<PhieuMuon> list = em.createQuery(
                        "SELECT p FROM PhieuMuon p WHERE p.maPhieuMuon = :ma",
                        PhieuMuon.class
                )
                .setParameter("ma", maPhieuMuon)
                .getResultList();

        return list.isEmpty() ? null : list.get(0);
    }
}