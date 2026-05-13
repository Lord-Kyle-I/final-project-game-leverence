package leverencek;

import leverencek.factories.*;
import leverencek.rooms.EmptyRoom;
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
    private boolean hasWon;
    public static EmptyRoom emptyRoom = new EmptyRoom("Pitch blackness.");

    public Game() {
        normalRoomFactory = new NormalRoomFactory();
        monsterRoomFactory = new MonsterRoomFactory();
        portalRoomFactory = new PortalRoomFactory();
        swordRoomFactory = new SwordRoomFactory();
        treasureRoomFactory = new TreasureRoomFactory();
        hasWon = false;
        generateRooms();
        player = new Player(startRoom, 100.0);
    }

    public void run() {
        while(player.isAlive() && !hasWon) {
            player.takeTurn();
        }

        if(IOFacade.getLetter("Press 'y' to reset the game.") == 'y') {
            GameManager.getInstance().setGame(new Game());
            GameManager.getInstance().getGame().run();
        } else {
            System.out.println("Thanks for playing!");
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
                        rooms[i][j] = emptyRoom;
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
        if (room != null) {
            if(i - 1 >= 0) {
                room.setNorthRoom(rooms[i - 1][j]);
            } else {
                room.setNorthRoom(emptyRoom);
            }
            if(i + 1 < rooms.length) {
                room.setSouthRoom(rooms[i + 1][j]);
            } else {
                room.setSouthRoom(emptyRoom);
            }
            if(j - 1 >= 0) {
                room.setWestRoom(rooms[i][j - 1]);
            } else {
                room.setWestRoom(emptyRoom);
            }
            if(j + 1 < rooms[i].length) {
                room.setEastRoom(rooms[i][j + 1]);
            } else {
                room.setEastRoom(emptyRoom);
            }
        }
    }

    public void setHasWon(boolean hasWon) {
        this.hasWon = hasWon;
    }

    public boolean hasWon() {
        return hasWon;
    }
}
