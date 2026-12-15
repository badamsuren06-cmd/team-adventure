
/**
 * Write a description of class Item here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class Item
{
    private String name;

    /** itemName нэртэй эд зүйл ("ном" гэх мэт). */
    public Item(String itemName) {
        name = itemName;
    }

    /** Эд зүйлийн нэр. */
    public String getName() {
        return name;
    }
}