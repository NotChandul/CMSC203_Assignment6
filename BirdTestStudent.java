/*
 * Class: CMSC203 CRN 20798
 * Instructor: Ahmed Tarek
 * Description: Student JUnit test class for Bird.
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

public class BirdTestStudent {

    private Bird bird;
    private final ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
    private final PrintStream originalOut = System.out;

    @BeforeEach
    public void setUp() {
        bird = new Bird("Gary", 1, "Parrot", "Red", "images/Bird.jpg");
        System.setOut(new PrintStream(outputStream));
    }

    @AfterEach
    public void tearDown() {
        System.setOut(originalOut);
        outputStream.reset();
    }

    @Test
    public void testGetName() {
        assertEquals("Gary", bird.getName());
    }

    @Test
    public void testGetAge() {
        assertEquals(1, bird.getAge());
    }

    @Test
    public void testGetSpecies() {
        assertEquals("Parrot", bird.getSpecies());
    }

    @Test
    public void testGetColor() {
        assertEquals("Red", bird.getColor());
    }

    @Test
    public void testGetImagePath() {
        assertEquals("images/Bird.jpg", bird.getImagePath());
    }

    @Test
    public void testToString() {
        String expected = "Bird [Name: Gary, Age: 1, Species: Parrot, Color: Red]";
        assertEquals(expected, bird.toString());
    }

    @Test
    public void testMakeSound() {
        bird.makeSound();
        assertEquals("Chirp!" + System.lineSeparator(), outputStream.toString());
    }

    @Test
    public void testMove() {
        bird.move();
        assertEquals("Flies around.", outputStream.toString().trim());
    }



}