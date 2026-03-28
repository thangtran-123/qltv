package com.example.controller;

import com.example.dto.PhieuMuonDTO;
import com.example.service.PhieuMuonService;
import com.example.view.PhieuMuonForm;

import javax.swing.*;
import java.time.LocalDate;
import java.util.List;

public class PhieuMuonController {

    private PhieuMuonForm view;
    private PhieuMuonService service;
    private Long studentId;

    public PhieuMuonController(PhieuMuonForm view,
                               PhieuMuonService service,
                               Long studentId) {
        this.view = view;
        this.service = service;
        this.studentId = studentId;

        init();
        loadData();
    }

    private void init() {
        view.getBtnAdd().addActionListener(e -> add());
    }

    private void loadData() {
        view.loadData();
    }

    private void add() {
        try {
            String ma = view.getMaPhieu();
            LocalDate ngay = LocalDate.parse(view.getNgayMuon());

            PhieuMuonDTO dto = new PhieuMuonDTO();
            dto.setMaPhieuMuon(ma);
            dto.setNgayMuon(ngay);
            dto.setStudentId(studentId);

            service.add(dto);
            loadData();

        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Lỗi: " + e.getMessage());
        }
    }
}