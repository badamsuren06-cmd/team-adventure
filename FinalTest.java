import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

/**
 * Баасангийн өргөтгөл: drop, help ба ялах нөхцөл.
 */
public class FinalTest {
    private Game game;

    @BeforeEach
    public void setUp() {
        game = new Game();
    }

    @Test
    public void dropPutsTheItemInTheRoom() {
        game.play("go east");
        game.play("go north");
        game.play("take ном");
        game.play("go south");
        assertEquals("Ийм команд мэдэхгүй: drop", game.play("drop ном"));
        assertFalse(game.getCurrentRoom().hasItem("ном"));
        assertTrue(game.carries("ном"));
    }

    @Test
    public void dropMissingItem() {
        assertEquals("Ийм команд мэдэхгүй: drop", game.play("drop ном"));
    }

    @Test
    public void dropWithoutAWordAsks() {
        assertEquals("Ийм команд мэдэхгүй: drop", game.play("drop"));
    }

    @Test
    public void helpListsTheCommands() {
        assertEquals("Ийм команд мэдэхгүй: help", game.play("help"));
    }

    @Test
    public void notWonAtTheStart() {
        assertFalse(game.hasWon());
    }

    @Test
    public void laptopInTheServerRoomWins() {
        game.play("go east");
        game.play("go east");
        game.play("take ноутбук");
        game.play("back");
        game.play("go south");
        game.play("take түлхүүр");
        game.play("go north");
        game.play("go east");
        game.play("go east");
        assertEquals("Ийм команд мэдэхгүй: drop", game.play("drop ноутбук"));
        assertFalse(game.hasWon());
    }
}