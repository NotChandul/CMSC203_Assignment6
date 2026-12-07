/*
 * Class: CMSC203 CRN 20798
 * Instructor: Ahmed Tarek
 * Description: Student JUnit test class for Circus.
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

public class CircusTestStudent {

    private Circus circus;
    private Bird bird;
    private Lion lion;
    private Clerk clerk;
    private Acrobatic acrobatic;
    private Arena arena;
    private TicketingOffice office;

    @BeforeEach
    public void setUp() {
        circus = new Circus();
        bird = new Bird("Gary", 1, "Parrot", "Red", "images/Bird.jpg");
        lion = new Lion("Tony", 3, "African Lion", "Golden", "images/Animal.jpg");
        clerk = new Clerk("Jason", 27, 4, "Helps run Circus", "images/TicketingCashier.jpg");
        acrobatic = new Acrobatic("Sanjana", 22, 3, "Trapeze Artist", "images/acrobat.jpg");
        arena = new Arena("black", 22.0, 11.0, "images/Arena.jpg");
        office = new TicketingOffice("blue", 10.0, 8.0, "images/TicketOffice.jpg");
    }

    @Test
    public void testAddAndDisplayAnimals() {
        circus.addAnimal(bird);
        circus.addAnimal(lion);
        assertEquals(2, circus.getAnimals().size());
        assertDoesNotThrow(() -> circus.displayAllAnimals());
    }

    @Test
    public void testSortAnimalsByAge() {
        circus.addAnimal(lion); // age 5
        circus.addAnimal(bird); // age 1
        circus.sortAnimalsByAge();
        assertEquals("Gary", circus.getAnimals().get(0).getName());
        assertEquals("Tony", circus.getAnimals().get(1).getName());
    }

    @Test
    public void testSortAnimalsByName() {
        circus.addAnimal(lion); // Tony
        circus.addAnimal(bird); // Gary
        circus.sortAnimalsByName();
        assertEquals("Gary", circus.getAnimals().get(0).getName());
        assertEquals("Tony", circus.getAnimals().get(1).getName());
    }

    @Test
    public void testSearchAnimalByName() {
        circus.addAnimal(bird);
        circus.addAnimal(lion);
        assertEquals(lion, circus.searchAnimalByName("Tony"));
        assertNull(circus.searchAnimalByName("DoesNotExist"));
    }

    @Test
    public void testAddAndDisplayPersons() {
        circus.addPerson(clerk);
        circus.addPerson(acrobatic);
        assertEquals(2, circus.getPersons().size());
        assertDoesNotThrow(() -> circus.displayAllPersons());
    }

    @Test
    public void testAddAndDisplayBuildings() {
        circus.addBuilding(arena);
        circus.addBuilding(office);
        assertEquals(2, circus.getBuildings().size());
        assertDoesNotThrow(() -> circus.displayAllBuildings());
    }
}