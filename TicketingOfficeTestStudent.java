/*
 * Class: CMSC203 CRN 20798
 * Instructor: Ahmed Tarek
 * Description: Student JUnit test class for TicketingOffice.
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

public class TicketingOfficeTestStudent {

    private TicketingOffice office;

    @BeforeEach
    public void setUp() {
        office = new TicketingOffice("blue", 10.0, 8.0, "images/TicketOffice.jpg");
    }

    @Test
    public void testSetAndGetSize() {
        assertEquals(10.0, office.getLength(), 0.001);
        assertEquals(8.0, office.getWidth(), 0.001);
        office.setSize(16.0, 10.0);
        assertEquals(16.0, office.getLength(), 0.001);
        assertEquals(10.0, office.getWidth(), 0.001);
    }

    @Test
    public void testSetAndGetColor() {
        assertEquals("blue", office.getColor());
        office.setColor("green");
        assertEquals("green", office.getColor());
    }

    @Test
    public void testSetAndGetBuildingType() {
        assertEquals("Ticketing Office", office.getBuildingType());
        office.setBuildingType("Box Office");
        assertEquals("Box Office", office.getBuildingType());
    }

    @Test
    public void testGetImagePath() {
        assertEquals("images/TicketOffice.jpg", office.getImagePath());
    }

    @Test
    public void testToString() {
        String expected = "Building Type: Ticketing Office\nColor: blue\nSize: 10.0 x 8.0";
        assertEquals(expected, office.toString());
    }

}