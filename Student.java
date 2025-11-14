package com.yaduraj.student;

public class Student {

    private String id;
    private String name;
    private String department;
    private double gpa;

    public Student(String id, String name, String department, double gpa) {
        this.id = id;
        this.name = name;
        this.department = department;
        this.gpa = gpa;
    }

    public String getId() { return id; }
    public String getName() { return name; }
    public String getDepartment() { return department; }
    public double getGpa() { return gpa; }

    public void validate() {
        if (id == null || id.isBlank())
            throw new RuntimeException("ID cannot be empty");
        if (name == null || name.isBlank())
            throw new RuntimeException("Name cannot be empty");
        if (department == null || department.isBlank())
            throw new RuntimeException("Department cannot be empty");
        if (gpa < 0.0 || gpa > 10.0)
            throw new RuntimeException("GPA must be between 0 and 10");
    }
}
