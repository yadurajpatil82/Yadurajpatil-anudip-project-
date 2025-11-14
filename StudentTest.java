package com.yaduraj.student;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class StudentTest {

    @Test
    void testValidStudent() {
        Student s = new Student("101", "Rohit", "CSE", 8.5);
        assertDoesNotThrow(s::validate);
    }

    @Test
    void testInvalidGpa() {
        Student s = new Student("101", "Rohit", "CSE", 15);
        assertThrows(RuntimeException.class, s::validate);
    }

    @Test
    void testEmptyName() {
        Student s = new Student("102", "", "IT", 7.5);
        assertThrows(RuntimeException.class, s::validate);
    }
}
