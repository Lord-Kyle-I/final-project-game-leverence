package leverencek.strategies;

import leverencek.rooms.Room;
import leverencek.GameManager;

public class NormalStrategy implements InteractStrategy{
    private double damage;

    public NormalStrategy(double damage) {
        this.damage = damage;
    }

    @Override
    public void interact(Room room) {
        Player player = GameManager.getInstance().getGame().getPlayer();
        System.out.println("You can hardly see what is ahead.");
        player.takeDamage(damage);
    }
}
