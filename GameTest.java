import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

/**
 * Game-ийн тест: кампус дотор явах.
 */
public class GameTest {
    private Game game;

    @BeforeEach
    public void setUp() {
        game = new Game();
    }

    @Test
    public void startsOutside() {
        assertEquals("гудамжинд", game.getCurrentRoom().getDescription());
    }

    @Test
    public void goEastEntersTheLobby() {
        game.goRoom("east");
        assertEquals("iCode Академийн лоббид", game.getCurrentRoom().getDescription());
    }

    @Test
    public void wallKeepsYouInPlace() {
        assertEquals("Тэр зүгт гарц алга!", game.goRoom("west"));
        assertEquals("гудамжинд", game.getCurrentRoom().getDescription());
    }

    @Test
    public void walkToTheLibrary() {
        game.goRoom("east");
        game.goRoom("north");
        String text = game.goRoom("east");
        assertEquals("Чи номын санд байна.\nГарц: west", text);
    }

    @Test
    public void playGoEast() {
        assertEquals("Чи iCode Академийн лоббид байна.\nГарц: north east south west",
                game.play("go east"));
    }

    @Test
    public void goWithoutDirectionAsks() {
        assertEquals("Хаашаа явах вэ?", game.play("go"));
    }

    @Test
    public void emptyLineAsks() {
        assertEquals("Юу хийх вэ?", game.play(""));
    }

    @Test
    public void unknownCommandIsNamed() {
        assertEquals("Ийм команд мэдэхгүй: dance", game.play("dance"));
    }

    @Test
    public void quitSaysGoodbye() {
        assertEquals("Баяртай!", game.play("quit"));
    }

    @Test
    public void lookShowsTheItems() {
        game.play("go east");
        game.play("go north");
        assertEquals("Чи ангид байна.\nГарц: east south\nЭд зүйл: ном маркер",
                game.play("look"));
    }

    @Test
    public void takeMovesTheItemIntoTheBag() {
        game.play("go east");
        game.play("go north");
        assertEquals("Авлаа: ном", game.play("take ном"));
        assertTrue(game.carries("ном"));
        assertEquals("Чи ангид байна.\nГарц: east south\nЭд зүйл: маркер",
                game.play("look"));
    }

    @Test
    public void takeMissingItem() {
        assertEquals("Энд тийм зүйл алга!", game.play("take ном"));
        assertFalse(game.carries("ном"));
    }

    @Test
    public void backAtTheStartHasNowhereToGo() {
        assertEquals("Буцах газар алга!", game.play("back"));
    }

    @Test
    public void backReturnsToTheLastRoom() {
        game.play("go east");
        game.play("go north");
        assertEquals("Чи iCode Академийн лоббид байна.\nГарц: north east south west",
                game.play("back"));
    }

    @Test
    public void backTwiceRetracesTheWalk() {
        game.play("go east");
        game.play("go north");
        game.play("back");
        game.play("back");
        assertEquals("гудамжинд", game.getCurrentRoom().getDescription());
    }

    @Test
    public void wallIsNotRemembered() {
        game.play("go west");
        assertEquals("Буцах газар алга!", game.play("back"));
    }
}
