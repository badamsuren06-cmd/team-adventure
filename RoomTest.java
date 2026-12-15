import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

/**
 * Room-ийн тест.
 */
public class RoomTest {
    private Room hall;
    private Room kitchen;
    private Room garden;

    @BeforeEach
    public void setUp() {
        hall = new Room("коридорт");
        kitchen = new Room("гал тогоонд");
        garden = new Room("цэцэрлэгт");
    }

    @Test
    public void exitLeadsToNeighbour() {
        hall.setExit("east", kitchen);
        assertEquals(kitchen, hall.getExit("east"));
    }

    @Test
    public void unknownExitIsNull() {
        hall.setExit("east", kitchen);
        assertNull(hall.getExit("west"));
    }

    @Test
    public void setExitReplacesTheOldOne() {
        hall.setExit("east", kitchen);
        hall.setExit("east", garden);
        assertEquals(garden, hall.getExit("east"));
    }

    @Test
    public void noExitsString() {
        assertEquals("Гарц:", hall.getExitString());
    }

    @Test
    public void exitStringListsExitsInOrder() {
        hall.setExit("west", garden);
        hall.setExit("north", kitchen);
        assertEquals("Гарц: north west", hall.getExitString());
    }

    @Test
    public void noItemsString() {
        assertEquals("Эд зүйл:", hall.getItemString());
    }

    @Test
    public void itemStringKeepsTheOrder() {
        hall.addItem(new Item("ном"));
        hall.addItem(new Item("цүнх"));
        assertEquals("Эд зүйл: ном цүнх", hall.getItemString());
    }

    @Test
    public void removeItemTakesItOut() {
        hall.addItem(new Item("ном"));
        hall.addItem(new Item("цүнх"));
        assertEquals("ном", hall.removeItem("ном").getName());
        assertEquals("Эд зүйл: цүнх", hall.getItemString());
    }

    @Test
    public void removeMissingItemIsNull() {
        hall.addItem(new Item("ном"));
        assertNull(hall.removeItem("цүнх"));
        assertEquals("Эд зүйл: ном", hall.getItemString());
    }
}
