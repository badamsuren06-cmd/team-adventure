/**
 * Command — тоглогчийн командын хоёр үг: "go east" → "go" ба "east".
 * Үг байхгүй бол null.
 */
public class Command {
    private String commandWord;
    private String secondWord;

    /** firstWord ба secondWord-оос тогтох команд (аль аль нь null байж болно). */
    public Command(String firstWord, String secondWord) {
        commandWord = firstWord;
        this.secondWord = secondWord;
    }

    /** Эхний үг ("go", "look", ...); хоосон мөр бол null. */
    public String getCommandWord() {
        return commandWord;
    }

    /** Хоёр дахь үг ("east", "ном", ...); байхгүй бол null. */
    public String getSecondWord() {
        return secondWord;
    }

    /** Хоёр дахь үг байвал true. */
    public boolean hasSecondWord() {
        return secondWord != null;
    }
}
