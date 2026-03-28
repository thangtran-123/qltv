package com.example.controller;

import com.example.dto.StudentDTO;
import com.example.service.StudentService;
import com.example.view.MainForm;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.util.List;

public class StudentController {

    private MainForm view;
    private StudentService service;

    public StudentController(MainForm view, StudentService service) {
        this.view = view;
        this.service = service;

        init();
        loadTable();
    }

    private void init() {
        view.btnAdd.addActionListener(e -> add());
        view.btnUpdate.addActionListener(e -> update());
        view.btnDelete.addActionListener(e -> delete());

        view.table.getSelectionModel().addListSelectionListener(e -> showDetail());
    }

    private void loadTable() {
        List<StudentDTO> list = service.getAll();
        DefaultTableModel model = (DefaultTableModel) view.table.getModel();
        model.setRowCount(0);

        for (StudentDTO s : list) {
            model.addRow(new Object[]{
                    s.getId(), s.getStudentCode(), s.getName(), s.getClassName()
            });
        }
    }

    private void add() {
        try {
            StudentDTO dto = new StudentDTO(null,
                    view.txtCode.getText().trim(),
                    view.txtName.getText().trim(),
                    view.txtClass.getText().trim());

            service.add(dto);
            loadTable();
            clearForm();
            JOptionPane.showMessageDialog(view, "Thêm sinh viên thành công");
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(view, ex.getMessage());
        }
    }

    private void update() {
        try {
            int row = view.table.getSelectedRow();
            if (row == -1) {
                JOptionPane.showMessageDialog(view, "Chọn sinh viên cần sửa");
                return;
            }

            Long id = (Long) view.table.getValueAt(row, 0);

            StudentDTO dto = new StudentDTO(id,
                    view.txtCode.getText().trim(),
                    view.txtName.getText().trim(),
                    view.txtClass.getText().trim());

            service.update(dto);
            loadTable();
            clearForm();
            JOptionPane.showMessageDialog(view, "Cập nhật thành công");
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(view, ex.getMessage());
        }
    }

    private void delete() {
        try {
            int row = view.table.getSelectedRow();
            if (row == -1) {
                JOptionPane.showMessageDialog(view, "Chọn sinh viên cần xóa");
                return;
            }

            Long id = (Long) view.table.getValueAt(row, 0);
            service.delete(id);
            loadTable();
            clearForm();
            JOptionPane.showMessageDialog(view, "Xóa thành công");
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(view, ex.getMessage());
        }
    }

    private void showDetail() {
        int row = view.table.getSelectedRow();
        if (row == -1) return;

        view.txtCode.setText(view.table.getValueAt(row, 1).toString());
        view.txtName.setText(view.table.getValueAt(row, 2).toString());
        view.txtClass.setText(view.table.getValueAt(row, 3).toString());
    }

    private void clearForm() {
        view.txtCode.setText("");
        view.txtName.setText("");
        view.txtClass.setText("");
    }
}