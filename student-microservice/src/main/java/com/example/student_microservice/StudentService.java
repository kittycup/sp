package com.example.student_microservice;

import org.springframework.stereotype.Service;
import java.util.*;

@Service
public class StudentService {
    private List<Student> students = new ArrayList<>();

    public StudentService() {
        students.add(new Student(1, "Alice", "Computer Science"));
        students.add(new Student(2, "Bob", "Mathematics"));
    }

    public List<Student> getAll() {
        return students;
    }

    public Student getById(int id) {
        return students.stream().filter(s -> s.getId() == id).findFirst().orElse(null);
    }

    public Student add(Student s) {
        students.add(s);
        return s;
    }
}
