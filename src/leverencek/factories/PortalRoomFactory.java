package leverencek.factories;

import leverencek.rooms.PortalRoom;
import leverencek.rooms.Room;

public class PortalRoomFactory implements RoomFactory {

    @Override
    public Room createRoom() {
        return new PortalRoom();
    }
}
