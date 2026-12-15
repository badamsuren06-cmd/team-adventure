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
        assertEquals("Тавилаа: ном", game.play("drop ном"));
        assertTrue(game.getCurrentRoom().hasItem("ном"));
        assertFalse(game.carries("ном"));
    }

    @Test
    public void dropMissingItem() {
        assertEquals("Цүнхэнд тийм зүйл алга!", game.play("drop ном"));
    }

    @Test
    public void dropWithoutAWordAsks() {
        assertEquals("Юуг тавих вэ?", game.play("drop"));
    }

    @Test
    public void helpListsTheCommands() {
        assertEquals("Командууд: go back look take drop help quit", game.play("help"));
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
        assertEquals("Тавилаа: ноутбук\nЧи яллаа! Ноутбукийг серверт хүргэлээ.",
                game.play("drop ноутбук"));
        assertTrue(game.hasWon());
    }
}
