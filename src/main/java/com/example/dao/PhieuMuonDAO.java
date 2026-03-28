package com.example.dao;

import com.example.entity.PhieuMuon;
import java.util.List;

public interface PhieuMuonDAO {
    List<PhieuMuon> findAll();
    void save(PhieuMuon pm);
    void update(PhieuMuon pm);
    void delete(Long id);
    PhieuMuon findById(Long id);
    PhieuMuon findByCode(String maPhieuMuon);
    List<PhieuMuon> findByStudentId(Long studentId);
}