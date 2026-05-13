package leverencek.strategies;

import leverencek.GameManager;
import leverencek.rooms.Room;

public class MonsterStrategy implements InteractStrategy{
    private double monsterHealth;
    private final double monsterDamageModifier;
    private final double monsterAttackPower;


    public MonsterStrategy(double monsterHealth, double monsterDamageModifier, double monsterAttackPower) {
        this.monsterHealth = monsterHealth;
        this.monsterDamageModifier = monsterDamageModifier;
        this.monsterAttackPower = monsterAttackPower;
    }

    @Override
    public void interact(Room room) {
        Player player = GameManager.getInstance().getGame().getPlayer();
        if (player.hasSword()) {
            monsterHealth -= monsterDamageModifier;
            player.setHasSword(false);

            if(monsterHealth <= 0) {
                System.out.println("The Taken King's son has been slain, and the moon enters a slumber not seen since the darkness arrived.");
                room.setInteractStrategy(new NormalStrategy(5));
            } else {
                System.out.println("Crota sneers at your puny attempts to destroy him.");
                player.setCurrentRoom(player.getLastRoom());
                player.getCurrentRoom().interact();
            }
        } else {
            System.out.println("Crota swings and strikes you with his bone crusher. You have been fatally wounded.");
            player.takeDamage(monsterAttackPower);
        }
    }
}
