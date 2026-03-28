package com.example.service;

import com.example.dao.BookDAO;
import com.example.dao.PhieuMuonDAO;
import com.example.dao.StudentDAO;
import com.example.dto.PhieuMuonDTO;
import com.example.entity.Book;
import com.example.entity.PhieuMuon;
import com.example.entity.Student;

import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

public class PhieuMuonService {

    private PhieuMuonDAO dao;
    private StudentDAO studentDAO;
    private BookDAO bookDAO;

    public PhieuMuonService(PhieuMuonDAO dao, StudentDAO studentDAO, BookDAO bookDAO) {
        this.dao = dao;
        this.studentDAO = studentDAO;
        this.bookDAO = bookDAO;
    }

    public List<PhieuMuonDTO> getAll() {
        return dao.findAll().stream().map(pm -> new PhieuMuonDTO(
                pm.getId(),
                pm.getMaPhieuMuon(),
                pm.getNgayMuon(),
                pm.getStudent().getId(),
                pm.getStudent().getName()
        )).collect(Collectors.toList());
    }

    public void add(PhieuMuonDTO dto, List<Long> bookIds) {
        if (dto.getMaPhieuMuon() == null || dto.getMaPhieuMuon().trim().isEmpty()) {
            throw new RuntimeException("Mã phiếu không được để trống");
        }

        if (dao.findByMaPhieuMuon(dto.getMaPhieuMuon()) != null) {
            throw new RuntimeException("Mã phiếu đã tồn tại");
        }

        if (dto.getNgayMuon() == null) {
            throw new RuntimeException("Ngày mượn không được để trống");
        }

        // ===== CONSTRAINT NGÀY =====
        if (dto.getNgayMuon().isBefore(LocalDate.now())) {
            throw new RuntimeException("Ngày mượn không được nhỏ hơn ngày hiện tại");
        }

        if (bookIds == null || bookIds.isEmpty()) {
            throw new RuntimeException("Phiếu mượn phải có ít nhất 1 sách");
        }

        Student student = studentDAO.findById(dto.getStudentId());
        if (student == null) {
            throw new RuntimeException("Không tìm thấy sinh viên");
        }

        List<Book> books = bookIds.stream()
                .map(bookDAO::findById)
                .toList();

        if (books.contains(null)) {
            throw new RuntimeException("Có sách không tồn tại");
        }

        PhieuMuon pm = new PhieuMuon();
        pm.setMaPhieuMuon(dto.getMaPhieuMuon());
        pm.setNgayMuon(dto.getNgayMuon());
        pm.setStudent(student);
        pm.setBooks(books);

        dao.save(pm);
    }
    public List<PhieuMuonDTO> getByStudentId(Long studentId) {
        return dao.findByStudentId(studentId).stream()
                .map(pm -> new PhieuMuonDTO(
                        pm.getId(),
                        pm.getMaPhieuMuon(),
                        pm.getNgayMuon(),
                        pm.getStudent().getId(),
                        pm.getStudent().getName()
                ))
                .toList();
    }
}