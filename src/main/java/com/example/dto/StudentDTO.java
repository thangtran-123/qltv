package com.example.dto;

public class StudentDTO {
    private Long id;
    private String studentCode;
    private String name;
    private String className;

    public StudentDTO() {}

    public StudentDTO(Long id, String studentCode, String name, String className) {
        this.id = id;
        this.studentCode = studentCode;
        this.name = name;
        this.className = className;
    }

    public Long getId() {
        return id;
    }

    public String getStudentCode() {
        return studentCode;
    }

    public String getName() {
        return name;
    }

    public String getClassName() {
        return className;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setStudentCode(String studentCode) {
        this.studentCode = studentCode;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setClassName(String className) {
        this.className = className;
    }

    public boolean isValid() {
        return studentCode != null && !studentCode.isEmpty()
                && name != null && !name.isEmpty();
    }
}