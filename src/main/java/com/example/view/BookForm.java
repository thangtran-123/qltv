package com.example.view;

import com.example.dto.BookDTO;
import com.example.service.BookService;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class BookForm extends JFrame {

    private Long phieuMuonId;
    private BookService bookService;

    private JTable table;
    private DefaultTableModel tableModel;

    private JButton btnAddBook;
    private JButton btnDeleteBook;
    private JButton btnRefresh;

    public BookForm(Long phieuMuonId, BookService bookService) {
        this.phieuMuonId = phieuMuonId;
        this.bookService = bookService;

        setTitle("Sách đang mượn");
        setSize(700, 400);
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
            public boolean isCellEditable(int r, int c) {
                return false;
            }
        };

        table = new JTable(tableModel);
        add(new JScrollPane(table), BorderLayout.CENTER);

        // ===== BUTTON PANEL =====
        JPanel buttonPanel = new JPanel(new FlowLayout());

        btnAddBook = new JButton("Thêm sách");
        btnDeleteBook = new JButton("Xóa sách khỏi phiếu");
        btnRefresh = new JButton("Refresh");

        buttonPanel.add(btnAddBook);
        buttonPanel.add(btnDeleteBook);
        buttonPanel.add(btnRefresh);

        add(buttonPanel, BorderLayout.SOUTH);

        // ===== EVENT =====
        btnAddBook.addActionListener(e -> openAddBookForm());
        btnDeleteBook.addActionListener(e -> removeBook());
        btnRefresh.addActionListener(e -> loadData());
    }

    private void loadData() {
        tableModel.setRowCount(0);

        List<BookDTO> list = bookService.getByPhieuMuonId(phieuMuonId);

        for (BookDTO b : list) {
            tableModel.addRow(new Object[]{
                    b.getId(),
                    b.getBookCode(),
                    b.getName(),
                    b.getAuthor()
            });
        }
    }

    private void openAddBookForm() {
        AddBookToPhieuMuonForm form = new AddBookToPhieuMuonForm(phieuMuonId, bookService);
        form.setVisible(true);
    }

    private void removeBook() {
        try {
            int row = table.getSelectedRow();

            if (row == -1) {
                JOptionPane.showMessageDialog(this, "Chọn sách cần xóa!");
                return;
            }

            Long bookId = (Long) table.getValueAt(row, 0);

            int confirm = JOptionPane.showConfirmDialog(
                    this,
                    "Bạn có chắc muốn xóa sách này khỏi phiếu mượn?",
                    "Xác nhận",
                    JOptionPane.YES_NO_OPTION
            );

            if (confirm == JOptionPane.YES_OPTION) {
                bookService.removeBookFromPhieuMuon(phieuMuonId, bookId);
                loadData();
                JOptionPane.showMessageDialog(this, "Xóa sách khỏi phiếu mượn thành công!");
            }

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Lỗi: " + e.getMessage());
        }
    }
}