package com.example.dao;

import com.example.entity.PhieuMuon;
import java.util.List;

public interface PhieuMuonDAO {
    List<PhieuMuon> findAll();
    void save(PhieuMuon pm);
    void delete(Long id);
    List<PhieuMuon> findByStudentId(Long studentId);
    PhieuMuon findByMaPhieuMuon(String maPhieuMuon);
}