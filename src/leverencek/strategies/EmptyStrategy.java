package leverencek.strategies;

import leverencek.GameManager;
import leverencek.rooms.Room;

public class EmptyStrategy implements InteractStrategy{

    @Override
    public void interact(Room room) {
        Player player = GameManager.getInstance().getGame().getPlayer();
        player.takeDamage(player.getHealth());
    }
}
