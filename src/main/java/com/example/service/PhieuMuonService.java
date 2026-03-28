package com.example.service;

import com.example.dao.PhieuMuonDAO;
import com.example.dao.StudentDAO;
import com.example.dto.PhieuMuonDTO;
import com.example.entity.PhieuMuon;
import com.example.entity.Student;

import java.util.List;
import java.util.stream.Collectors;

public class PhieuMuonService {

    private PhieuMuonDAO dao;
    private StudentDAO studentDAO;

    public PhieuMuonService(PhieuMuonDAO dao, StudentDAO studentDAO) {
        this.dao = dao;
        this.studentDAO = studentDAO;
    }

    public List<PhieuMuonDTO> getAll() {
        return dao.findAll().stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }

    public void add(PhieuMuonDTO dto) {
        if (dto.getMaPhieuMuon() == null || dto.getMaPhieuMuon().trim().isEmpty()) {
            throw new RuntimeException("Mã phiếu không được để trống");
        }

        if (dto.getNgayMuon() == null) {
            throw new RuntimeException("Ngày mượn không được để trống");
        }

        if (dao.findByCode(dto.getMaPhieuMuon()) != null) {
            throw new RuntimeException("Mã phiếu đã tồn tại");
        }

        Student student = studentDAO.findById(dto.getStudentId());
        if (student == null) {
            throw new RuntimeException("Không tìm thấy sinh viên");
        }

        PhieuMuon pm = new PhieuMuon();
        pm.setMaPhieuMuon(dto.getMaPhieuMuon());
        pm.setNgayMuon(dto.getNgayMuon());
        pm.setStudent(student);

        dao.save(pm);
    }

    public void delete(Long id) {
        dao.delete(id);
    }

    public List<PhieuMuonDTO> getByStudentId(Long studentId) {
        return dao.findByStudentId(studentId).stream()
                .map(this::toDTO)
                .toList();
    }

    private PhieuMuonDTO toDTO(PhieuMuon pm) {
        return new PhieuMuonDTO(
                pm.getId(),
                pm.getMaPhieuMuon(),
                pm.getNgayMuon(),
                pm.getStudent().getId(),
                pm.getStudent().getName()
        );
    }
}