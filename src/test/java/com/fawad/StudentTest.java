package com.fawad;

import com.fawad.model.Student;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class StudentTest {

    @Test
    public void testStudentCreation() {

        Student student = new Student(
                1,
                "Ali",
                20,
                "CS",
                "ali@gmail.com"
        );

        assertEquals("Ali", student.getName());
        assertEquals(20, student.getAge());
        assertEquals("CS", student.getDepartment());
        assertEquals("ali@gmail.com", student.getEmail());
    }
}