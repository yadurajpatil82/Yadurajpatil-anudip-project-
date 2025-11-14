package com.yaduraj.student;

import java.util.Collection;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class StudentManager {

    private Map<String, Student> studentMap = new ConcurrentHashMap<>();

    public void addStudent(String id, String name, String dept, double gpa) {
        Student student = new Student(id, name, dept, gpa);
        student.validate();

        if (studentMap.containsKey(id))
            throw new RuntimeException("Student with same ID already exists");

        studentMap.put(id, student);
    }

    public Collection<Student> getAllStudents() {
        return studentMap.values();
    }
}
