package com.example.dto;

import java.time.LocalDate;

public class PhieuMuonDTO {

    private Long id;
    private String maPhieuMuon;
    private LocalDate ngayMuon;
    private Long studentId;
    private String studentName;

    public PhieuMuonDTO() {}

    public PhieuMuonDTO(Long id, String maPhieuMuon, LocalDate ngayMuon,
                        Long studentId, String studentName) {
        this.id = id;
        this.maPhieuMuon = maPhieuMuon;
        this.ngayMuon = ngayMuon;
        this.studentId = studentId;
        this.studentName = studentName;
    }

    // ===== GETTER =====
    public Long getId() {
        return id;
    }

    public String getMaPhieuMuon() {
        return maPhieuMuon;
    }

    public LocalDate getNgayMuon() {
        return ngayMuon;
    }

    public Long getStudentId() {
        return studentId;
    }

    public String getStudentName() {
        return studentName;
    }

    // ===== SETTER =====
    public void setId(Long id) {
        this.id = id;
    }

    public void setMaPhieuMuon(String maPhieuMuon) {
        this.maPhieuMuon = maPhieuMuon;
    }

    public void setNgayMuon(LocalDate ngayMuon) {
        this.ngayMuon = ngayMuon;
    }

    public void setStudentId(Long studentId) {
        this.studentId = studentId;
    }

    public void setStudentName(String studentName) {
        this.studentName = studentName;
    }

    @Override
    public String toString() {
        return "PhieuMuonDTO{" +
                "id=" + id +
                ", maPhieuMuon='" + maPhieuMuon + '\'' +
                ", ngayMuon=" + ngayMuon +
                ", studentId=" + studentId +
                ", studentName='" + studentName + '\'' +
                '}';
    }
}