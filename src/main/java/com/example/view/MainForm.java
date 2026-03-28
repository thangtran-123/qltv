package com.example.view;

import com.example.service.BookService;
import com.example.service.PhieuMuonService;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class MainForm extends JFrame {

    public JTable table;
    public JTextField txtCode, txtName, txtClass;
    public JButton btnAdd, btnUpdate, btnDelete, btnPhieuMuon;
    private PhieuMuonService phieuMuonService;
    private BookService bookService;
    private Font f = new Font("Times New Roman", Font.PLAIN,20);
    public MainForm(PhieuMuonService phieuMuonService, BookService bookService) {
        this.phieuMuonService = phieuMuonService;
        this.bookService = bookService;

        setTitle("Quản lý");
        setSize(800, 500);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout());
        this.setLocationRelativeTo(null);

        // ===== TABLE (CENTER) =====
        table = new JTable(new DefaultTableModel(
                new Object[]{"ID", "MSSV", "Tên", "Lớp"}, 0
        ) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false; // tất cả đều không edit
            }
        });

        // ===== FORM (NORTH) =====
        JPanel formPanel = new JPanel();
        formPanel.setBorder(BorderFactory.createTitledBorder("Ô nhập thông tin"));
        formPanel.setLayout(new GridLayout(3, 2, 5, 5)); // 4 dòng, mỗi dòng 2 cột
        formPanel.add(new JLabel("MSSV:"));
        txtCode = new JTextField();
        formPanel.add(txtCode);

        formPanel.add(new JLabel("Họ và tên:"));
        txtName = new JTextField();
        formPanel.add(txtName);

        formPanel.add(new JLabel("Lớp:"));
        txtClass = new JTextField();
        formPanel.add(txtClass);

        // ===== BUTTON PANEL =====
        JPanel buttonPanel = new JPanel(new GridLayout(1,4));

        btnAdd = new JButton("Add");
        btnUpdate = new JButton("Update");
        btnDelete = new JButton("Delete");
        btnPhieuMuon = new JButton("Phiếu mượn của sinh viên này");


        buttonPanel.add(btnAdd);
        buttonPanel.add(btnUpdate);
        buttonPanel.add(btnDelete);
        buttonPanel.add(btnPhieuMuon);
        btnPhieuMuon.addActionListener(e -> openPhieuMuonForm());

        JPanel center = new JPanel();
        center.setLayout(new BorderLayout());
        center.add(buttonPanel,BorderLayout.NORTH);
        center.add(new JScrollPane(table),BorderLayout.CENTER);

        this.add(formPanel,BorderLayout.NORTH);
        this.add(center,BorderLayout.CENTER);



    }

    private void openPhieuMuonForm() {
        int selectedRow = table.getSelectedRow();

        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, "Chọn sinh viên trước!");
            return;
        }

        Object value = table.getValueAt(selectedRow, 0);
        Long studentId = Long.parseLong(value.toString());
        PhieuMuonForm form = new PhieuMuonForm(studentId, phieuMuonService, bookService);
        form.setVisible(true);
    }

    public void loadData(java.util.List<com.example.dto.StudentDTO> list) {
        DefaultTableModel model = (DefaultTableModel) table.getModel();
        model.setRowCount(0);

        for (com.example.dto.StudentDTO s : list) {
            model.addRow(new Object[]{
                    s.getId(),
                    s.getStudentCode(),
                    s.getName(),
                    s.getClassName()
            });
        }
    }
}