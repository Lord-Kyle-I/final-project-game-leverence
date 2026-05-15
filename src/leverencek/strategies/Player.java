package leverencek.strategies;

import leverencek.GameManager;
import leverencek.IOFacade;
import leverencek.rooms.Room;

public class Player {
    private final String name;
    private Room lastRoom;
    private Room currentRoom;
    private double health;
    private boolean hasSword;

    public Player(Room room, Double health) {
        name = IOFacade.getString("Enter your name, guardian: ");
        currentRoom = room;
        this.health = health;
    }

    public void takeTurn() {
        currentRoom.interact();
        boolean hasWon = GameManager.getInstance().getGame().hasWon();
        if (isAlive() && !hasWon) {
            currentRoom.playWarnings();
            System.out.println();
            if(health > 50) {
                System.out.println("Your in good spirits and the darkness is present, but not overwhelming");
            } else if (health > 25) {
                System.out.println("The thralls seem to be getting closer...");
            } else {
                System.out.println("The darkness is nearly consuming.");
            }
            GameManager.getInstance().setLastState(GameManager.getInstance().getGame());
            char direction = IOFacade.getLetter("\n\nWhere do you wish to move to? (n/s/e/w)");
            boolean tryAgain = true;
            lastRoom = currentRoom;
            while(tryAgain) {
                switch (direction) {
                    case 'n':
                        currentRoom = currentRoom.getNorthRoom();
                        tryAgain = false;
                        break;
                    case 's':
                        currentRoom = currentRoom.getSouthRoom();
                        tryAgain = false;
                        break;
                    case 'e':
                        currentRoom = currentRoom.getEastRoom();
                        tryAgain = false;
                        break;
                    case 'w':
                        currentRoom = currentRoom.getWestRoom();
                        tryAgain = false;
                        break;
                    // This case is purely for testing purposes. Uncomment when doing tests
//                    case 't':
//                        GameManager.getInstance().getGame().setHasWon(true);
//                        GameManager.getInstance().setGame(null);
//                        tryAgain = false;
//                        break;
                    default:
                        direction = IOFacade.getLetter("Please enter a proper input.");
                        break;
                }
            }
        } else if(!hasWon) {
            System.out.println("You're overwhelmed by hundreds of thrall. The darkness has consumed you.");
        }
    }

    protected void setHasSword(boolean hasSword) {
        this.hasSword = hasSword;
    }

    public Room getLastRoom() {
        return lastRoom;
    }

    public boolean hasSword() {
        return hasSword;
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

    public double getHealth() {
        return health;
    }

    protected Room getCurrentRoom() {
        return currentRoom;
    }

    public String getName() {
        return name;
    }
}
