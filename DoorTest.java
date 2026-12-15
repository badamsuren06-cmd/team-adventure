import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

/**
 * Түгжээтэй хаалганы тест: Room-ийн түгжээ ба Game дотор түлхүүрээр онгойлгох.
 */
public class DoorTest {
    private Room hall;
    private Room kitchen;
    private Game game;

    @BeforeEach
    public void setUp() {
        hall = new Room("коридорт");
        kitchen = new Room("гал тогоонд");
        hall.setExit("east", kitchen);
        game = new Game();
    }

    @Test
    public void newExitIsNotLocked() {
        assertFalse(hall.isLocked("east"));
    }

    @Test
    public void lockedExitIsLocked() {
        hall.lockExit("east", "red");
        assertTrue(hall.isLocked("east"));
    }

    @Test
    public void rightCodeUnlocks() {
        hall.lockExit("east", "red");
        assertTrue(hall.unlock("east", "red"));
        assertFalse(hall.isLocked("east"));
    }

    @Test
    public void wrongCodeKeepsItLocked() {
        hall.lockExit("east", "red");
        assertFalse(hall.unlock("east", "blue"));
        assertTrue(hall.isLocked("east"));
    }

    @Test
    public void lockedDoorStopsYou() {
        game.play("go east");
        game.play("go east");
        assertEquals("Хаалга түгжээтэй!", game.play("go east"));
        assertEquals("компьютерын лабораторид", game.getCurrentRoom().getDescription());
    }

    @Test
    public void keyOpensTheDoor() {
        game.play("go east");
        game.play("go south");
        game.play("take түлхүүр");
        game.play("go north");
        game.play("go east");
        assertEquals("Чи серверийн өрөөнд байна.\nГарц: west", game.play("go east"));
    }

    @Test
    public void unlockOpenExitIsFalse() {
        assertFalse(hall.unlock("east", "red"));
    }

    @Test
    public void lockedDoorIsNotRemembered() {
        game.play("go east");
        game.play("go east");
        game.play("go east");
        game.play("back");
        assertEquals("iCode Академийн лоббид", game.getCurrentRoom().getDescription());
    }

    @Test
    public void itemNamedKeyIsNotAKey() {
        game.play("go east");
        game.play("go east");
        game.getCurrentRoom().addItem(new Item("түлхүүр"));
        game.play("take түлхүүр");
        assertEquals("Хаалга түгжээтэй!", game.play("go east"));
    }
}
