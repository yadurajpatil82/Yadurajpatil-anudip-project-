package com.yaduraj.student;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class StudentManagerTest {

    @Test
    void testAddStudentSuccessfully() {
        StudentManager manager = new StudentManager();
        manager.addStudent("101", "Rohit", "CSE", 9.1);
        assertEquals(1, manager.getAllStudents().size());
    }

    @Test
    void testDuplicateStudent() {
        StudentManager manager = new StudentManager();
        manager.addStudent("101", "Rohit", "CSE", 9.1);
        assertThrows(RuntimeException.class, () ->
            manager.addStudent("101", "Rohit", "CSE", 9.1)
        );
    }
}
