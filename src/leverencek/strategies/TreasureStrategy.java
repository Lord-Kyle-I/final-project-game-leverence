package leverencek.strategies;

import leverencek.GameManager;
import leverencek.rooms.Room;

public class TreasureStrategy implements InteractStrategy {
    @Override
    public void interact(Room room) {
        System.out.println("An exotic chest. Eyes Up, Guardian. You rue the day. RIP LANCE REDDICK");

        GameManager.getInstance().getGame().setHasWon(true);
    }
}
