package leverencek.strategies;

import leverencek.GameManager;
import leverencek.rooms.Room;

public class SwordStrategy implements InteractStrategy{
    @Override
    public void interact(Room room) {
        Player player = GameManager.getInstance().getGame().getPlayer();

        System.out.println("You pry The Sword of Crota from the Swordbearer. This is your salvation.");
        player.setHasSword(true);
    }
}
