package leverencek.factories;

import leverencek.rooms.Room;
import leverencek.rooms.SwordRoom;

public class SwordRoomFactory implements RoomFactory {

    @Override
    public Room createRoom() {
        return new SwordRoom("Is that, no... The Sword of Crota?");
    }
}
