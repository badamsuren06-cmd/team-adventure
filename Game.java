import java.util.ArrayList;
/**
 * Game — iCode кампусын текст адал явдал.
 * Өрөөнүүдийг үүсгэж холбоно, тоглогч аль өрөөнд байгааг санана.
 */
public class Game {
    private Room currentRoom;
    private String description;
    private ArrayList<Item> bag;
    private Parser parser;
    private ArrayList<Room> history;

    /** Газрын зургийг үүсгээд гудамжнаас эхэлнэ. */
    public Game() {
        Room outside = new Room("гудамжинд");
        Room lobby = new Room("iCode Академийн лоббид");
        Room classroom = new Room("ангид");
        Room lab = new Room("компьютерын лабораторид");
        Room library = new Room("номын санд");
        Room cafe = new Room("цайны газарт");
        Room restroom = new Room("Угаалгын өрөө");

        outside.setExit("east", lobby);
        lobby.setExit("west", outside);
        lobby.setExit("north", classroom);
        lobby.setExit("east", lab);
        lobby.setExit("south", cafe);
        classroom.setExit("south", lobby);
        classroom.setExit("east", library);
        lab.setExit("west", lobby);
        library.setExit("west", classroom);
        cafe.setExit("north", lobby);
        restroom.setExit("north", cafe);
        cafe.setExit("south", restroom);
        classroom.addItem(new Item("ном"));
        classroom.addItem(new Item("маркер"));
        lab.addItem(new Item("ноутбук"));
        cafe.addItem(new Item("түлхүүр"));
        currentRoom = outside;
        bag = new ArrayList<>();
        parser = new Parser();
        history = new ArrayList<>();

        currentRoom = outside;
    }

    /** Одоо байгаа өрөө. */
    public Room getCurrentRoom() {
        return currentRoom;
    }

    /**
     * direction зүгт явна. Гарц байвал шилжээд шинэ өрөөний урт тайлбарыг,
     * үгүй бол "Тэр зүгт гарц алга!" буцаана.
     * TODO: currentRoom.getExit-ээр хөрш өрөөг ав.
     */
    public String goRoom(String direction) {
        Room next = currentRoom.getExit(direction);
        if (next == null) {
            return "Тэр зүгт гарц алга!";
        }
        history.add(currentRoom);
        currentRoom = next;
        return currentRoom.getLongDescription();
    }
    
    public String takeItem(String name){
        Item item = currentRoom.removeItem(name);
        if ( item == null){
            return "Энд тийм зүйл алга!";
        }
        bag.add(item);
        return "Авлаа: " + name;
    }
    
    public String play(String line) {
        return processCommand(parser.parse(line));
    }
    
    public boolean tryUnlock(String direction) {
        for (Item item : bag) {
            if (item instanceof Key) {
                Key key = (Key) item;
                if (currentRoom.unlock(direction, key.getCode())) {
                    return true;
                }
            }
        }
        return false;
    }
    
    public String goBack(){
        if (history.isEmpty()){
            return "Буцах газар алга!";
        }
        currentRoom = history.remove(history.size() - 1);
        return currentRoom.getLongDescription();
    }
    
    public String processCommand(Command command){
        String word = command.getCommandWord();
        if (word == null){
            return "Юу хийх вэ?";
        }
        if (word.equals("go")){
            if (!command.hasSecondWord()){
                return "Хаашаа явах вэ?";
            }
            return goRoom(command.getSecondWord());
        }
        if (word.equals("look")){
            return currentRoom.getLongDescription();
        }
        if (word.equals("take")){
            if (!command.hasSecondWord()){
                return "Юуг авах вэ?";
            }
             return takeItem(command.getSecondWord());
        }
        if (word.equals("quit")){
            return "Баяртай!";
        }
        if (word.equals("back")){
            return goBack();
        }
        return "Ийм команд мэдэхгүй: " + word;
    }
    
    
}
