/*
 * Class: CMSC203 CRN 20798
 * Instructor: Ahmed Tarek
 * Description: Student JUnit test class for Arena.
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

public class ArenaTestStudent {

    private Arena arena;

    @BeforeEach
    public void setUp() {
        arena = new Arena("black", 22.0, 11.0, "images/Arena.jpg");
    }

    @Test
    public void testSetAndGetSize() {
        assertEquals(22.0, arena.getLength(), 0.001);
        assertEquals(11.0, arena.getWidth(), 0.001);
        arena.setSize(30.0, 15.0);
        assertEquals(30.0, arena.getLength(), 0.001);
        assertEquals(15.0, arena.getWidth(), 0.001);
    }

    @Test
    public void testSetAndGetColor() {
        assertEquals("black", arena.getColor());
        arena.setColor("red");
        assertEquals("red", arena.getColor());
    }

    @Test
    public void testSetAndGetBuildingType() {
        assertEquals("Arena", arena.getBuildingType());
        arena.setBuildingType("Main Arena");
        assertEquals("Main Arena", arena.getBuildingType());
    }

    @Test
    public void testGetImagePath() {
        assertEquals("images/Arena.jpg", arena.getImagePath());
    }

    @Test
    public void testToString() {
        String expected = "\nBuilding Type: Arena \nColor: black \nSize: 22.0 x 11.0\n";
        assertEquals(expected, arena.toString());
    }
}