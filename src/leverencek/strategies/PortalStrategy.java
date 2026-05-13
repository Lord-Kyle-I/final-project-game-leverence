package leverencek.strategies;

import leverencek.GameManager;
import leverencek.rooms.Room;

import java.util.Random;

public class PortalStrategy implements InteractStrategy {
    private final Random random;

    public PortalStrategy(Random random) {
        this.random = random;
    }

    @Override
    public void interact(Room room) {
        Player player = GameManager.getInstance().getGame().getPlayer();

        System.out.println("You step into the black portal.");
        int loc = random.nextInt(0, 4);
        switch (loc) {
            case 0:
                player.setCurrentRoom(room.getNorthRoom());
                break;
            case 1:
                player.setCurrentRoom(room.getSouthRoom());
                break;
            case 2:
                player.setCurrentRoom(room.getEastRoom());
                break;
            case 3:
                player.setCurrentRoom(room.getWestRoom());
                break;
        }
        player.getCurrentRoom().interact();
    }
}
