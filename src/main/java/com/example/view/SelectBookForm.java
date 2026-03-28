package com.example.view;

import com.example.dto.BookDTO;
import com.example.service.BookService;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.ArrayList;
import java.util.List;

public class SelectBookForm extends JDialog {

    private BookService bookService;
    private JTable table;
    private DefaultTableModel tableModel;
    private JButton btnConfirm;
    private JButton btnCancel;

    private List<Long> selectedBookIds = new ArrayList<>();
    private boolean confirmed = false;

    public SelectBookForm(JFrame parent, BookService bookService) {
        super(parent, "Chọn sách cho phiếu mượn", true);
        this.bookService = bookService;

        setSize(700, 400);
        setLocationRelativeTo(parent);
        setLayout(new BorderLayout());

        initUI();
        loadData();
    }

    private void initUI() {
        tableModel = new DefaultTableModel(
                new Object[]{"Chọn", "ID", "Mã sách", "Tên sách", "Tác giả"}, 0
        ) {
            @Override
            public Class<?> getColumnClass(int columnIndex) {
                if (columnIndex == 0) return Boolean.class;
                return Object.class;
            }

            @Override
            public boolean isCellEditable(int row, int column) {
                return column == 0;
            }
        };

        table = new JTable(tableModel);
        add(new JScrollPane(table), BorderLayout.CENTER);

        btnConfirm = new JButton("Xác nhận");
        btnCancel = new JButton("Hủy");

        JPanel bottom = new JPanel(new FlowLayout());
        bottom.add(btnConfirm);
        bottom.add(btnCancel);

        add(bottom, BorderLayout.SOUTH);

        btnConfirm.addActionListener(e -> confirmSelection());
        btnCancel.addActionListener(e -> dispose());
    }

    private void loadData() {
        tableModel.setRowCount(0);
        List<BookDTO> books = bookService.getAll();

        for (BookDTO b : books) {
            tableModel.addRow(new Object[]{
                    false,
                    b.getId(),
                    b.getBookCode(),
                    b.getName(),
                    b.getAuthor()
            });
        }
    }

    private void confirmSelection() {
        selectedBookIds.clear();

        for (int i = 0; i < tableModel.getRowCount(); i++) {
            Boolean checked = (Boolean) tableModel.getValueAt(i, 0);
            if (checked != null && checked) {
                Long bookId = Long.parseLong(tableModel.getValueAt(i, 1).toString());
                selectedBookIds.add(bookId);
            }
        }

        confirmed = true;
        dispose();
    }

    public List<Long> getSelectedBookIds() {
        return selectedBookIds;
    }

    public boolean isConfirmed() {
        return confirmed;
    }
}