package com.example.service;

import com.example.model.Student;
import java.util.List;

public interface StudentService {
    void addStudent(Student s);
    void updateStudent(Student s);
    void deleteStudent(int id);
    Student getStudent(int id);
    List<Student> getAllStudents();
    void payFee(int id, double amount);
    void refundFee(int id, double amount);
}
