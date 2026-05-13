package leverencek.strategies;

import leverencek.rooms.Room;
import leverencek.GameManager;

public class NormalStrategy implements InteractStrategy{
    @Override
    public void interact(Room room) {
        System.out.println("You can hardly see what is ahead.");
    }
}
