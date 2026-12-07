/*
 * Class: CMSC203 CRN 20798
 * Instructor: Ahmed Tarek
 * Description: Student JUnit test class for Lion.
 * Due: 12/07/2026
 * Platform/compiler: Eclipse IDE / macOS
 * I pledge that I have completed the programming assignment independently.
 * I have not copied the code from a student or any source.
 * I have not given my code to any student.
 * Print your Name here: Chandul Somaweera
 */

import static org.junit.jupiter.api.Assertions.*;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class LionTestStudent {

    private Lion lion;
    private final ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
    private final PrintStream originalOut = System.out;

    @BeforeEach
    public void setUp() {
        lion = new Lion("Tony", 3, "African Lion", "Golden", "images/Animal.jpg");
        System.setOut(new PrintStream(outputStream));
    }

    @AfterEach
    public void tearDown() {
        System.setOut(originalOut);
        outputStream.reset();
    }

    @Test
    public void testGetName() {
        assertEquals("Tony", lion.getName());
    }

    @Test
    public void testGetAge() {
        assertEquals(3, lion.getAge());
    }

    @Test
    public void testGetSpecies() {
        assertEquals("African Lion", lion.getSpecies());
    }

    @Test
    public void testGetColor() {
        assertEquals("Golden", lion.getColor());
    }

    @Test
    public void testGetImagePath() {
        assertEquals("images/Animal.jpg", lion.getImagePath());
    }

    @Test
    public void testToString() {
        String expected = "Lion [Name: Tony, Age: 3, Species: African Lion, Color: Golden]"; 
        assertEquals(expected, lion.toString());
    }


    @Test
    public void testMakeSound() {
        lion.makeSound();
        assertEquals("Roar!" + System.lineSeparator(), outputStream.toString());
    }

    @Test
    public void testMove() {
        lion.move();
        String output = outputStream.toString().replace("\r\n", "\n");
        assertEquals("Prowls around.\n\n", output);
    }
}