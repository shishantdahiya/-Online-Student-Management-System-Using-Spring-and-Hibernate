package com.example.service;

import com.example.dao.StudentDAO;
import com.example.model.Student;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

@Service
@Transactional
public class StudentServiceImpl implements StudentService {
    @Autowired
    private StudentDAO dao;

    public void addStudent(Student s) { dao.save(s); }
    public void updateStudent(Student s) { dao.update(s); }
    public void deleteStudent(int id) { dao.delete(id); }
    public Student getStudent(int id) { return dao.get(id); }
    public List<Student> getAllStudents() { return dao.list(); }

    public void payFee(int id, double amount) {
        Student s = dao.get(id);
        if (s != null) {
            s.setFeeBalance(s.getFeeBalance() - amount);
            dao.update(s);
        }
    }

    public void refundFee(int id, double amount) {
        Student s = dao.get(id);
        if (s != null) {
            s.setFeeBalance(s.getFeeBalance() + amount);
            dao.update(s);
        }
    }
}
