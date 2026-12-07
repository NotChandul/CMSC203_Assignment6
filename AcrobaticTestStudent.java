/*
 * Class: CMSC203 CRN 20798
 * Instructor: Ahmed Tarek
 * Description: Student JUnit test class for Acrobatic.
 * Due: 12/07/2026
 * Platform/compiler: Eclipse IDE / macOS
 * I pledge that I have completed the programming assignment independently.
 * I have not copied the code from a student or any source.
 * I have not given my code to any student.
 * Print your Name here: Chandul Somaweera
 */

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class AcrobaticTestStudent {

    private Acrobatic acrobatic;

    @BeforeEach
    public void setUp() {
        acrobatic = new Acrobatic("Sanjana", 22, 3, "Trapeze Artist", "images/acrobat.jpg");
    }

    @Test
    public void testGetName() {
        assertEquals("Sanjana", acrobatic.getName());
    }

    @Test
    public void testGetAge() {
        assertEquals(22, acrobatic.getAge());
    }

    @Test
    public void testGetYearsWorked() {
        assertEquals(3, acrobatic.getYearsWorked());
    }

    @Test
    public void testGetJob() {
        assertEquals("Trapeze Artist", acrobatic.getJob());
    }

    @Test
    public void testGetImagePath() {
        assertEquals("images/acrobat.jpg", acrobatic.getImagePath());
    }

    @Test
    public void testToString() {
        String expected = "Acrobatic - Name: Sanjana, Age: 22, Job: Trapeze Artist, Years Worked: 3";
        assertEquals(expected, acrobatic.toString());
    }
}