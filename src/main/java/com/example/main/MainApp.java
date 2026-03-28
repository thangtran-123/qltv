package com.example.main;

import com.example.controller.StudentController;
import com.example.dao.BookDAO;
import com.example.dao.PhieuMuonDAO;
import com.example.dao.StudentDAO;
import com.example.dao.impl.BookDAOImpl;
import com.example.dao.impl.PhieuMuonDAOImpl;
import com.example.dao.impl.StudentDAOImpl;
import com.example.service.BookService;
import com.example.service.PhieuMuonService;
import com.example.service.StudentService;
import com.example.view.MainForm;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

public class MainApp {

    public static void main(String[] args) {

        EntityManagerFactory emf = Persistence.createEntityManagerFactory("PU");
        EntityManager em = emf.createEntityManager();

        BookDAO bookDAO = new BookDAOImpl(em);
        StudentDAO studentDAO = new StudentDAOImpl(em);
        PhieuMuonDAO pmDAO = new PhieuMuonDAOImpl(em);

        BookService bookService = new BookService(bookDAO);
        StudentService studentService = new StudentService(studentDAO);
        PhieuMuonService phieuMuonService = new PhieuMuonService(pmDAO, studentDAO, bookDAO);

        MainForm form = new MainForm(phieuMuonService, bookService);
        new StudentController(form, studentService);

        form.setVisible(true);
    }
}