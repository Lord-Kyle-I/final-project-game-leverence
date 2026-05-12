package leverencek;

import leverencek.factories.*;
import leverencek.rooms.Room;
import leverencek.strategies.Player;

public class Game {
    private Player player;
    private final String[][] ROOM_TEMPLATE =
            {
                    {".", "x", ".", "o"},
                    {"s", "&", "|", "|"},
                    {"|", "|", "|", "."},
                    {".", "o", "^", "|"}
            };
    private Room[][] rooms;
    private Room startRoom;
    private RoomFactory normalRoomFactory;
    private RoomFactory monsterRoomFactory;
    private RoomFactory portalRoomFactory;
    private RoomFactory swordRoomFactory;
    private RoomFactory treasureRoomFactory;

    public Game() {
        normalRoomFactory = new NormalRoomFactory();
        monsterRoomFactory = new MonsterRoomFactory();
        portalRoomFactory = new PortalRoomFactory();
        swordRoomFactory = new SwordRoomFactory();
        treasureRoomFactory = new TreasureRoomFactory();
        generateRooms();
        player = new Player(startRoom);
    }

    public void run() {
        while(player.isAlive()) {
            player.takeTurn();
        }
    }

    public Player getPlayer() {
        return player;
    }

    private void generateRooms() {
        rooms = new Room[ROOM_TEMPLATE.length][ROOM_TEMPLATE[0].length];
        for(int i = 0; i < ROOM_TEMPLATE.length; i++) {
            for (int j = 0; j < ROOM_TEMPLATE[i].length; j++) {
                switch (ROOM_TEMPLATE[i][j]) {
                    case "^":
                        rooms[i][j] = normalRoomFactory.createRoom();
                        startRoom = rooms[i][j];
                        break;
                    case ".":
                        rooms[i][j] = null;
                        break;
                    case "|":
                        rooms[i][j] = normalRoomFactory.createRoom();
                        break;
                    case "x":
                        rooms[i][j] = treasureRoomFactory.createRoom();
                        break;
                    case "o":
                        rooms[i][j] = portalRoomFactory.createRoom();
                        break;
                    case "s":
                        rooms[i][j] = swordRoomFactory.createRoom();
                        break;
                    case "&":
                        rooms[i][j] = monsterRoomFactory.createRoom();
                        break;
                }
            }
        }

        for(int i = 0; i < rooms.length; i++) {
            for (int j = 0; j < rooms[i].length; j++) {
                setRoomLocations(rooms[i][j], i, j);
            }
        }
    }
    private void setRoomLocations(Room room, int i, int j) {
        if(i - 1 >= 0) {
            room.setNorthRoom(rooms[i - 1][j]);
        } else {
            room.setNorthRoom(null);
        }
        if(i + 1 < rooms.length) {
            room.setSouthRoom(rooms[i + 1][j]);
        } else {
            room.setSouthRoom(null);
        }
        if(j - 1 >= 0) {
            room.setWestRoom(rooms[i][j - 1]);
        } else {
            room.setWestRoom(null);
        }
        if(j + 1 < rooms[i].length) {
            room.setEastRoom(rooms[i][j + 1]);
        } else {
            room.setEastRoom(null);
        }

    }
}
