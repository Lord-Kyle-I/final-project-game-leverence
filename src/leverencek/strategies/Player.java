package leverencek.strategies;

import leverencek.rooms.Room;

public class Player {
    private String name;
    private Room currentRoom;
    private double health;
    private boolean hasSword;

    public Player(Room room) {
        // TODO: Need to get name here from user
        currentRoom = room;
        health = 100;
    }

    public void takeTurn() {
        currentRoom.interact();
        if (isAlive()) {
            if(health > 50) {
                System.out.println("Your in good spirits and the darkness is present, but not overwhelming");
            } else if (health > 25) {
                System.out.println("Your in good spirits and the darkness is present, but not overwhelming");
            } else {

            }
            System.out.println("Where do you wish to ");
        }
    }

    protected void setHasSword(boolean hasSword) {
        this.hasSword = hasSword;
    }

    protected void takeDamage(double damage) {
        health -= damage;
    }

    public boolean isAlive() {
        return health > 0;
    }

    protected void setCurrentRoom(Room currentRoom) {
        this.currentRoom = currentRoom;
    }
}
