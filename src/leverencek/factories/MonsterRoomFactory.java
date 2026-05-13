package leverencek.factories;

import leverencek.rooms.MonsterRoom;
import leverencek.rooms.Room;

public class MonsterRoomFactory implements RoomFactory {

    @Override
    public Room createRoom() {
        return new MonsterRoom("You can feel the presence of Crota, son of Oryx. Dread consumes you.",
                100, 50, 100);
    }
}
