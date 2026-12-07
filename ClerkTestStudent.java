/*
 * Class: CMSC203 CRN 20798
 * Instructor: Ahmed Tarek
 * Description: Student JUnit test class for Clerk.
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

public class ClerkTestStudent {

    private Clerk clerk;

    @BeforeEach
    public void setUp() {
        clerk = new Clerk("Jason", 27, 4, "Helps run circus", "images/TicketingCashier.jpg");
    }

    @Test
    public void testGetName() {
        assertEquals("Jason", clerk.getName());
    }

    @Test
    public void testGetAge() {
        assertEquals(27, clerk.getAge());
    }

    @Test
    public void testGetYearsWorked() {
        assertEquals(4, clerk.getYearsWorked());
    }

    @Test
    public void testGetJob() {
        assertEquals("Helps run circus", clerk.getJob());
    }

    @Test
    public void testGetImagePath() {
        assertEquals("images/TicketingCashier.jpg", clerk.getImagePath());
    }

    @Test
    public void testToString() {
        String expected = "Clerk - Name: Jason, Age: 27, Job: Helps run circus, Years Worked: 4";
        assertEquals(expected, clerk.toString());
    }
}