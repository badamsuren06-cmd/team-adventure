import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

/**
 * Parser-ийн тест: мөр → эхний ба хоёр дахь үг.
 */
public class ParserTest {
    private Parser parser;

    @BeforeEach
    public void setUp() {
        parser = new Parser();
    }

    @Test
    public void twoWords() {
        Command command = parser.parse("go east");
        assertEquals("go", command.getCommandWord());
        assertEquals("east", command.getSecondWord());
    }

    @Test
    public void oneWord() {
        Command command = parser.parse("look");
        assertEquals("look", command.getCommandWord());
        assertNull(command.getSecondWord());
    }

    @Test
    public void extraSpaces() {
        Command command = parser.parse("  go   north ");
        assertEquals("go", command.getCommandWord());
        assertEquals("north", command.getSecondWord());
    }

    @Test
    public void capitals() {
        Command command = parser.parse("Take Ном");
        assertEquals("take", command.getCommandWord());
        assertEquals("ном", command.getSecondWord());
    }

    @Test
    public void emptyLine() {
        Command command = parser.parse("   ");
        assertNull(command.getCommandWord());
        assertNull(command.getSecondWord());
    }
}
