package model;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */


/**
 *
 * @author ABI-PRATAMA
 */
public class Course {
    
    private String CourseCode;
    private String courseName;
    private int sks;
    private int semester;
    
    public Course(String CourseCode,
                  String CourseName,
                  int sks,
                  int semester) {
        this.CourseCode = CourseCode;
        this.courseName = CourseName;
        this.sks = sks;
        this.semester = semester;
    }
    
    @Override
    public String toString() {
        return this.courseName;
    }
    public String getCourseCode() {
        return CourseCode;
    }
    public String getCourseName() {
        return courseName;
    }
    public int getSKS(){
        return sks;
    }
    public int getSemester() {
        return semester;
    }
}
