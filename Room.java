import java.util.ArrayList;
import java.util.HashMap;

/**
 * Room — адал явдлын нэг өрөө: тайлбар, гарцууд, түгжээ ба эд зүйлс.
 * Гарц бүр: чиглэл ("north", "east", ...) → хөрш өрөө; түгжээ бүр: чиглэл → код.
 */
public class Room {
    private String description;
    private HashMap<String, Room> exits;
    private ArrayList<Item> items;
    private HashMap<String, String> locks;

    /** roomDescription тайлбартай, гарцгүй, эд зүйлгүй өрөө. */
    public Room(String roomDescription) {
        description = roomDescription;
        exits = new HashMap<>();
        items = new ArrayList<>();
        locks = new HashMap<>();
    }

    /** Өрөөний тайлбар ("ангид" гэх мэт). */
    public String getDescription() {
        return description;
    }

    /** direction зүгт neighbor өрөө рүү гарц тавина. */
    public void setExit(String direction, Room neighbor) {
        exits.put(direction, neighbor);
    }

    /** direction зүгийн хөрш өрөө; гарц байхгүй бол null. */
    public Room getExit(String direction) {
        return exits.get(direction);
    }

    /** direction зүгийн гарцыг code кодоор түгжинэ. */
    public void lockExit(String direction, String code) {
        locks.put(direction, code);
    }

    /** direction зүгийн гарц түгжээтэй бол true. */
    public boolean isLocked(String direction) {
        return locks.containsKey(direction);
    }

    /** code нь direction зүгийн түгжээний код бол түгжээг авч true; үгүй бол false. */
    public boolean unlock(String direction, String code) {
        if (code.equals(locks.get(direction))) {
            locks.remove(direction);
            return true;
        }
        return false;
    }

    /** "Гарц: north east" — байгаа гарцууд north, east, south, west дарааллаар. */
    public String getExitString() {
        String text = "Гарц:";
        String[] order = {"north", "east", "south", "west"};
        for (String direction : order) {
            if (exits.containsKey(direction)) {
                text = text + " " + direction;
            }
        }
        return text;
    }

    /** item-ийг өрөөнд тавина. */
    public void addItem(Item item) {
        items.add(item);
    }

    /** "Эд зүйл: ном цүнх" — нэмсэн дарааллаар. */
    public String getItemString() {
        String text = "Эд зүйл:";
        for (Item item : items) {
            text = text + " " + item.getName();
        }
        return text;
    }

    /** name нэртэй эд зүйлийг өрөөнөөс гаргаж буцаана; байхгүй бол null. */
    public Item removeItem(String name) {
        for (int i = 0; i < items.size(); i++) {
            if (items.get(i).getName().equals(name)) {
                return items.remove(i);
            }
        }
        return null;
    }

    /** name нэртэй эд зүйл өрөөнд байвал true. */
    public boolean hasItem(String name) {
        for (Item item : items) {
            if (item.getName().equals(name)) {
                return true;
            }
        }
        return false;
    }

    /** "Чи ангид байна.", гарцууд, эд зүйл байвал тэдгээр — тус бүр шинэ мөрөнд. */
    public String getLongDescription() {
        String text = "Чи " + description + " байна.\n" + getExitString();
        if (!items.isEmpty()) {
            text = text + "\n" + getItemString();
        }
        return text;
    }
}
