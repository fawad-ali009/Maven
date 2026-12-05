package com.fawad.service;

import com.fawad.dao.StudentDAO;
import com.fawad.model.Student;

public class StudentService {

    StudentDAO dao = new StudentDAO();

    public void addStudent(Student student) {
        dao.addStudent(student);
    }

    public void viewStudents() {
        dao.viewStudents();
    }

    public void searchStudent(int id) {
        dao.searchStudent(id);
    }

    public void updateStudent(Student student) {
        dao.updateStudent(student);
    }

    public void deleteStudent(int id) {
        dao.deleteStudent(id);
    }
}