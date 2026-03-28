package com.example.view;

import com.example.dto.PhieuMuonDTO;
import com.example.service.BookService;
import com.example.service.PhieuMuonService;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.time.LocalDate;
import java.util.List;

public class PhieuMuonForm extends JFrame {

    private Long studentId;
    private PhieuMuonService service;

    private JTable table;
    private DefaultTableModel tableModel;

    private JTextField txtMaPhieu;
    private JTextField txtNgayMuon;

    private JButton btnAdd;
    private JButton btnBook;

    private BookService bookService;

    public PhieuMuonForm(Long studentId,
                         PhieuMuonService service,
                         BookService bookService) {

        this.studentId = studentId;
        this.service = service;
        this.bookService = bookService;

        setTitle("Phiếu mượn");
        setSize(600, 400);
        setLocationRelativeTo(null);

        initUI();
        txtNgayMuon.setText(LocalDate.now().toString());
        loadData();
    }

    private void initUI() {
        setLayout(new BorderLayout());

        JPanel top = new JPanel(new GridLayout(2, 2, 5, 5));

        top.add(new JLabel("Mã phiếu:"));
        txtMaPhieu = new JTextField();
        top.add(txtMaPhieu);

        top.add(new JLabel("Ngày mượn (yyyy-MM-dd):"));
        txtNgayMuon = new JTextField();
        top.add(txtNgayMuon);

        add(top, BorderLayout.NORTH);

        tableModel = new DefaultTableModel(
                new Object[]{"ID", "Mã phiếu", "Ngày mượn"}, 0
        ) {
            public boolean isCellEditable(int r, int c) {
                return false;
            }
        };

        table = new JTable(tableModel);
        add(new JScrollPane(table), BorderLayout.CENTER);

        btnAdd = new JButton("Thêm phiếu mượn");
        btnBook = new JButton("Các sách đang mượn");

        JPanel buttonPanel = new JPanel(new FlowLayout());
        buttonPanel.add(btnAdd);
        buttonPanel.add(btnBook);

        add(buttonPanel, BorderLayout.SOUTH);

        btnAdd.addActionListener(e -> addPhieuMuon());
        btnBook.addActionListener(e -> openBookForm());
    }

    public void loadData() {
        tableModel.setRowCount(0);

        List<PhieuMuonDTO> list = service.getByStudentId(studentId);

        for (PhieuMuonDTO dto : list) {
            tableModel.addRow(new Object[]{
                    dto.getId(),
                    dto.getMaPhieuMuon(),
                    dto.getNgayMuon()
            });
        }
    }

    private void addPhieuMuon() {
        try {
            String maPhieuStr = txtMaPhieu.getText().trim();

            if (maPhieuStr.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Mã phiếu không được để trống!");
                return;
            }

            if (!maPhieuStr.matches("^PM\\d{3}$")) {
                JOptionPane.showMessageDialog(this, "Mã phiếu phải đúng định dạng PM001, PM002...");
                return;
            }

            String ngayMuonStr = txtNgayMuon.getText().trim();
            LocalDate ngayMuon;

            try {
                ngayMuon = LocalDate.parse(ngayMuonStr);
            } catch (Exception e) {
                JOptionPane.showMessageDialog(this, "Ngày phải đúng định dạng yyyy-MM-dd (VD: 2025-01-01)");
                return;
            }

            // ===== MỞ FORM CHỌN SÁCH =====
            SelectBookForm selectBookForm = new SelectBookForm(this, bookService);
            selectBookForm.setVisible(true);

            // Nếu user bấm hủy
            if (!selectBookForm.isConfirmed()) {
                return;
            }

            List<Long> selectedBookIds = selectBookForm.getSelectedBookIds();

            if (selectedBookIds == null || selectedBookIds.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Phiếu mượn phải có ít nhất 1 sách!");
                return;
            }

            PhieuMuonDTO dto = new PhieuMuonDTO();
            dto.setMaPhieuMuon(maPhieuStr);
            dto.setNgayMuon(ngayMuon);
            dto.setStudentId(studentId);

            service.add(dto, selectedBookIds);

            loadData();

            txtMaPhieu.setText("");
            txtNgayMuon.setText("");

            JOptionPane.showMessageDialog(this, "Thêm phiếu mượn thành công");

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Lỗi hệ thống: " + e.getMessage());
        }
    }

    private void openBookForm() {
        int row = table.getSelectedRow();

        if (row == -1) {
            JOptionPane.showMessageDialog(this, "Chọn phiếu mượn trước!");
            return;
        }

        Long phieuMuonId = Long.parseLong(table.getValueAt(row, 0).toString());

        BookForm form = new BookForm(phieuMuonId, bookService);
        form.setVisible(true);
    }

    public JButton getBtnAdd() {
        return btnAdd;
    }

    public JButton getBtnBook() {
        return btnBook;
    }

    public String getMaPhieu() {
        return txtMaPhieu.getText();
    }

    public String getNgayMuon() {
        return txtNgayMuon.getText();
    }

    public JTable getTable() {
        return table;
    }
}