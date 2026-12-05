package com.fawad;
import com.fawad.model.Student;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class StudentValidationTest {
    @Test
    public void testStudentAge()
    {
        Student student = new Student(
                1,
                "Fawad",
                20,
                "CS-Ai",
                "fawadghumro@gmail.com");


        assertTrue(student.getAge()>0);
    }
}
