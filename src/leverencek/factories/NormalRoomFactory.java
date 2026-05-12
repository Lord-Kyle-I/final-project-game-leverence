package leverencek.factories;

import leverencek.rooms.NormalRoom;
import leverencek.rooms.Room;

public class NormalRoomFactory implements RoomFactory {

    @Override
    public Room createRoom() {
        return new NormalRoom();
    }
}
