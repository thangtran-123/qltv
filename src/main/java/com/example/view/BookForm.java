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
    private JButton btnRefresh;

    public BookForm(Long phieuMuonId, BookService bookService) {
        this.phieuMuonId = phieuMuonId;
        this.bookService = bookService;

        setTitle("Sách đang mượn");
        setSize(500, 400);
        setLocationRelativeTo(null);

        initUI();
        loadData();
    }

    private void initUI() {
        setLayout(new BorderLayout());

        tableModel = new DefaultTableModel(
                new Object[]{"ID", "Mã sách", "Tên sách", "Tác giả"}, 0
        ) {
            public boolean isCellEditable(int r, int c) {
                return false;
            }
        };

        table = new JTable(tableModel);
        add(new JScrollPane(table), BorderLayout.CENTER);

        btnRefresh = new JButton("Refresh");
        JPanel bottom = new JPanel(new FlowLayout());
        bottom.add(btnRefresh);
        add(bottom, BorderLayout.SOUTH);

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
}