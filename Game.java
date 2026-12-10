
/**
 * Game — iCode кампусын текст адал явдал.
 * Өрөөнүүдийг үүсгэж холбоно, тоглогч аль өрөөнд байгааг санана.
 */
public class Game {
    private Room currentRoom;
    private String description;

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
        Room nextRoom = currentRoom.getExit(direction);
        if (nextRoom == null){
            return "Тэр зүгт гарц алга!";
        }
        currentRoom = nextRoom;
        return currentRoom.getLongDescription();
    }
}
