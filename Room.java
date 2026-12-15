import java.util.HashMap;
import java.util.ArrayList;
/**
 * Room — адал явдлын нэг өрөө: тайлбар ба гарцууд.
 * Гарц бүр: чиглэл ("north", "east", ...) → хөрш өрөө.
 */
public class Room {
    private String description;
    private HashMap<String, Room> exits;
    private ArrayList<Item> items;
    private HashMap<String, String> locks;

    /** roomDescription тайлбартай, гарцгүй өрөө. */
    public Room(String roomDescription) {
        description = roomDescription;
        exits = new HashMap<>();
        items = new ArrayList<>();
    }

    /** Өрөөний тайлбар ("ангид" гэх мэт). */
    public String getDescription() {
        return description;
    }

    /**
     * direction зүгт neighbor өрөө рүү гарц тавина.
     * TODO: exits-д хадгал.
     */
    public void setExit(String direction, Room neighbor) {
        exits.put(direction, neighbor);
    }

    /**
     * direction зүгийн хөрш өрөө; гарц байхгүй бол null.
     * TODO: exits-ээс ав.
     */
    public Room getExit(String direction) {
        return exits.get(direction);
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

    /**
     * "Гарц: north east" — байгаа гарцууд north, east, south, west дарааллаар.
     * TODO: чиглэл бүрт containsKey-ээр шалга.
     */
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
    
    public void addItem(Item item){
        items.add(item);
    }
    
    public String getItemString(){
        String text = "Эд зүйл:";
        for (Item item : items){
            text = text + " " + item.getName();
        }
        return text;
    }
    
    public Item removeItem(String name){
        for (int i = 0; i < items.size(); i++){
            if (items.get(i).getName().equals(name)){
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
    

       public String getLongDescription() {
        String text = "Чи " + description + " байна.\n" + getExitString();
        if (!items.isEmpty()) {
            text = text + "\n" + getItemString();
        }
        return text;
    }
}