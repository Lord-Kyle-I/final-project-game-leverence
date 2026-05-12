package leverencek.factories;

import leverencek.rooms.MonsterRoom;
import leverencek.rooms.Room;

public class MonsterRoomFactory implements RoomFactory {

    @Override
    public Room createRoom() {
        return new MonsterRoom();
    }
}
