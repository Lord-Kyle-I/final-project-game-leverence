package leverencek.factories;

import leverencek.rooms.Room;
import leverencek.rooms.TreasureRoom;

public class TreasureRoomFactory implements RoomFactory {

    @Override
    public Room createRoom() {
        return new TreasureRoom("A light...");
    }
}
