package com.example.view;

import com.example.dto.BookDTO;
import com.example.service.BookService;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class AddBookToPhieuMuonForm extends JFrame {

    private Long phieuMuonId;
    private BookService bookService;

    private JTable table;
    private DefaultTableModel tableModel;

    private JButton btnAddBook;
    private JButton btnRefresh;

    public AddBookToPhieuMuonForm(Long phieuMuonId, BookService bookService) {
        this.phieuMuonId = phieuMuonId;
        this.bookService = bookService;

        setTitle("Thêm sách vào phiếu mượn");
        setSize(650, 400);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);

        initUI();
        loadData();
    }

    private void initUI() {
        setLayout(new BorderLayout());

        // ===== TABLE =====
        tableModel = new DefaultTableModel(
                new Object[]{"ID", "Mã sách", "Tên sách", "Tác giả"}, 0
        ) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        table = new JTable(tableModel);
        add(new JScrollPane(table), BorderLayout.CENTER);

        // ===== BUTTON PANEL =====
        JPanel buttonPanel = new JPanel(new FlowLayout());

        btnAddBook = new JButton("Thêm sách vào phiếu");
        btnRefresh = new JButton("Refresh");

        buttonPanel.add(btnAddBook);
        buttonPanel.add(btnRefresh);

        add(buttonPanel, BorderLayout.SOUTH);

        // ===== EVENT =====
        btnAddBook.addActionListener(e -> addBookToPhieuMuon());
        btnRefresh.addActionListener(e -> loadData());
    }

    private void loadData() {
        tableModel.setRowCount(0);

        // Lấy danh sách sách CHƯA có trong phiếu mượn
        List<BookDTO> list = bookService.getNotInPhieuMuon(phieuMuonId);

        for (BookDTO b : list) {
            tableModel.addRow(new Object[]{
                    b.getId(),
                    b.getBookCode(),
                    b.getName(),
                    b.getAuthor()
            });
        }
    }

    private void addBookToPhieuMuon() {
        try {
            int row = table.getSelectedRow();

            if (row == -1) {
                JOptionPane.showMessageDialog(this, "Chọn sách trước!");
                return;
            }

            Long bookId = (Long) table.getValueAt(row, 0);

            bookService.addBookToPhieuMuon(phieuMuonId, bookId);

            JOptionPane.showMessageDialog(this, "Thêm sách vào phiếu mượn thành công!");

            loadData();

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Lỗi: " + e.getMessage());
        }
    }
}