import java.util.ArrayList;
/**
 * Game — iCode кампусын текст адал явдал.
 * Өрөөнүүдийг үүсгэж холбоно, тоглогч аль өрөөнд байгаа, хаанаас ирсэн, цүнхэнд юу байгааг санана.
 */
public class Game {
    private Room currentRoom;
    private Parser parser;
     private String description;
    private ArrayList<Item> bag;
    private ArrayList<Room> history;

    /** Газрын зургийг үүсгээд гудамжнаас эхэлнэ. */
    public Game() {
        Room outside = new Room("гудамжинд");
        Room lobby = new Room("iCode Академийн лоббид");
        Room classroom = new Room("ангид");
        Room lab = new Room("компьютерын лабораторид");
        Room library = new Room("номын санд");
        Room cafe = new Room("цайны газарт");
        Room server = new Room("серверийн өрөөнд");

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
        lab.setExit("east", server);
        server.setExit("west", lab);
        lab.lockExit("east", "server");

        classroom.addItem(new Item("ном"));
        classroom.addItem(new Item("маркер"));
        lab.addItem(new Item("ноутбук"));
        cafe.addItem(new Key("түлхүүр", "server"));

        currentRoom = outside;
        parser = new Parser();
        bag = new ArrayList<>();
        history = new ArrayList<>();
    }

    /** Одоо байгаа өрөө. */
    public Room getCurrentRoom() {
        return currentRoom;
    }

    /** direction зүгт явна; гарц түгжээтэй бөгөөд цүнхэнд тохирох түлхүүр байхгүй бол "Хаалга түгжээтэй!". */
    public String goRoom(String direction) {
        Room next = currentRoom.getExit(direction);
        if (next == null) {
            return "Тэр зүгт гарц алга!";
        }
        if (currentRoom.isLocked(direction) && !tryUnlock(direction)) {
            return "Хаалга түгжээтэй!";
        }
        history.add(currentRoom);
        currentRoom = next;
        return currentRoom.getLongDescription();
    }

    /** Сүүлд ирсэн өрөө рүүгээ буцна; буцах газаргүй бол "Буцах газар алга!". */
    public String goBack() {
        if (history.isEmpty()) {
            return "Буцах газар алга!";
        }
        currentRoom = history.remove(history.size() - 1);
        return currentRoom.getLongDescription();
    }

    /** Тоглогчийн бичсэн мөрийг гүйцэтгээд хариуг буцаана. */
    public String play(String line) {
        return processCommand(parser.parse(line));
    }

    /** Цүнхэн дэх түлхүүр бүрээр direction зүгийн хаалгыг онгойлгохыг оролдоно; онгойвол true. */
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

    /**
     * name нэртэй эд зүйлийг цүнхнээс өрөөнд тавина: "Тавилаа: ном"; цүнхэнд байхгүй бол "Цүнхэнд тийм зүйл алга!".
     * TODO: дугаартай for-оор bag-аас хай; олдвол bag.remove(i)-ийг currentRoom.addItem-д өг.
     */
    public String dropItem(String name) {
        for (int i = 0; i < bag.size(); i++){
        if (bag.get(i).getName().equals(name)){
                currentRoom.addItem(bag.remove(i));
                return "Тавилаа: " + name;
            }
        }
        return "Цүнхэнд тийм зүйл алга!";
    }

    /**
     * Ноутбук серверийн өрөөнд байвал true.
     * TODO: currentRoom-ийн тайлбар "серверийн өрөөнд" бөгөөд hasItem("ноутбук").
     */
    public boolean hasWon() {
        return currentRoom.getDescription().equals("серверийн өрөөнд") && currentRoom.hasItem("ноутбук");
    }

    /** name нэртэй эд зүйл цүнхэнд байвал true. */
    public boolean carries(String name) {
        for (Item item : bag) {
            if (item.getName().equals(name)) {
                return true;
            }
        }
        return false;
    }

    /** name нэртэй эд зүйлийг өрөөнөөс цүнхэнд хийнэ: "Авлаа: ном"; байхгүй бол "Энд тийм зүйл алга!". */
    public String takeItem(String name) {
        Item item = currentRoom.removeItem(name);
        if (item == null) {
            return "Энд тийм зүйл алга!";
        }
        bag.add(item);
        return "Авлаа: " + name;
    }

    /**
     * Командын эхний үгээр go, back, look, take, drop, help, quit-ийн аль нэгийг хийнэ.
     * TODO: drop (хоёр дахь үггүй бол "Юуг тавих вэ?"; ялвал "\nЧи яллаа! Ноутбукийг серверт хүргэлээ." нэм), help.
     */
    public String processCommand(Command command) {
        String word = command.getCommandWord();
        if (word == null) {
            return "Юу хийх вэ?";
        }
        if (word.equals("go")) {
            if (!command.hasSecondWord()) {
                return "Хаашаа явах вэ?";
            }
            return goRoom(command.getSecondWord());
        }
        if (word.equals("back")) {
            return goBack();
        }
        if (word.equals("look")) {
            return currentRoom.getLongDescription();
        }
        if (word.equals("take")) {
            if (!command.hasSecondWord()) {
                return "Юуг авах вэ?";
            }
            return takeItem(command.getSecondWord());
        }
        
        if (word.equals("quit")) {
            return "Баяртай!";
        }
        return "Ийм команд мэдэхгүй: " + word;
    }
}
