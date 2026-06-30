/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controller;

import java.util.ArrayList;
import model.Student;
import dao.StudentDAO;
import java.util.List;

/**
 *
 * @author ABI-PRATAMA
 */
public class StudentController {
    private StudentDAO studentDAO = new StudentDAO();
    
    public int create(Student student) {
        return studentDAO.create(student);
    }
    
    public List<Student> getStudent() {
        return studentDAO.getStudent();
    }
    public List<Student> search(String keyword){
        return studentDAO.search(keyword);
    }
    public int update(Student student, String nim){
        return studentDAO.update(student, nim);
    }
    
    public int delate(String nim){
        return studentDAO.delate(nim);
    }
}
