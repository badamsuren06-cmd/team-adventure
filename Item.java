/**
 * Item — өрөөнд байх, тоглогчийн авч болох эд зүйл.
 */
public class Item {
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
