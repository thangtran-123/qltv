package com.example.dao;

import com.example.entity.Student;
import java.util.List;

public interface StudentDAO {
    List<Student> findAll();
    void save(Student student);
    void update(Student student);
    void delete(Long id);
    Student findById(Long id);
    Student findByCode(String studentCode);
}