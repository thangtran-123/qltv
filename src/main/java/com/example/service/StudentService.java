package com.example.service;

import com.example.dao.StudentDAO;
import com.example.dto.StudentDTO;
import com.example.entity.Student;

import java.util.List;
import java.util.stream.Collectors;

public class StudentService {

    private StudentDAO dao;

    public StudentService(StudentDAO dao) {
        this.dao = dao;
    }

    public List<StudentDTO> getAll() {
        return dao.findAll().stream().map(this::toDTO).collect(Collectors.toList());
    }

    public void add(StudentDTO dto) {
        validate(dto, true);
        dao.save(toEntity(dto));
    }

    public void update(StudentDTO dto) {
        if (dto.getId() == null) {
            throw new RuntimeException("Thiếu ID sinh viên");
        }
        validate(dto, false);
        dao.update(toEntity(dto));
    }

    public void delete(Long id) {
        dao.delete(id);
    }

    private void validate(StudentDTO dto, boolean isAdd) {
        if (dto.getStudentCode() == null || dto.getStudentCode().trim().isEmpty()) {
            throw new RuntimeException("MSSV không được để trống");
        }
        if (dto.getName() == null || dto.getName().trim().isEmpty()) {
            throw new RuntimeException("Tên sinh viên không được để trống");
        }
        if (dto.getClassName() == null || dto.getClassName().trim().isEmpty()) {
            throw new RuntimeException("Lớp không được để trống");
        }

        Student existing = dao.findByCode(dto.getStudentCode());
        if (isAdd && existing != null) {
            throw new RuntimeException("MSSV đã tồn tại");
        }

        if (!isAdd && existing != null && !existing.getId().equals(dto.getId())) {
            throw new RuntimeException("MSSV đã tồn tại");
        }
    }

    private StudentDTO toDTO(Student s) {
        return new StudentDTO(s.getId(), s.getStudentCode(), s.getName(), s.getClassName());
    }

    private Student toEntity(StudentDTO dto) {
        Student s = new Student();
        s.setId(dto.getId());
        s.setStudentCode(dto.getStudentCode());
        s.setName(dto.getName());
        s.setClassName(dto.getClassName());
        return s;
    }
}