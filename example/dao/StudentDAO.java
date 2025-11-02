package com.example.dao;

import com.example.model.Student;
import java.util.List;

public interface StudentDAO {
    void save(Student s);
    void update(Student s);
    void delete(int id);
    Student get(int id);
    List<Student> list();
}
