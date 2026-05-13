package leverencek.factories;

import leverencek.rooms.PortalRoom;
import leverencek.rooms.Room;

import java.util.Random;

public class PortalRoomFactory implements RoomFactory {

    @Override
    public Room createRoom() {
        return new PortalRoom("A strange glow.", new Random());
    }
}
