/**
 * Parser — тоглогчийн бичсэн мөрийг команд болгоно.
 */
public class Parser {

    /** "go east" → Command("go", "east"); "look" → Command("look", null); хоосон мөр → Command(null, null). */
    public Command parse(String line) {
        String[] words = line.trim().toLowerCase().split(" +");
        if (words[0].isEmpty()) {
            return new Command(null, null);
        }
        if (words.length == 1) {
            return new Command(words[0], null);
        }
        return new Command(words[0], words[1]);
    }
}
