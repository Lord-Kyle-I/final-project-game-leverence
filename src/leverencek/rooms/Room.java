package leverencek.rooms;

import leverencek.strategies.InteractStrategy;

public abstract class Room {
    private Room northRoom;
    private Room southRoom;
    private Room eastRoom;
    private Room westRoom;

    private InteractStrategy interactStrategy;
    private String warning;

    public Room(String warning) { this.warning = warning; }

    public void setInteractStrategy(InteractStrategy interactStrategy) {
        this.interactStrategy = interactStrategy;
    }

    public Room getNorthRoom() {
        return northRoom;
    }

    public Room getSouthRoom() {
        return southRoom;
    }

    public void setNorthRoom(Room northRoom) {
        this.northRoom = northRoom;
    }

    public void setSouthRoom(Room southRoom) {
        this.southRoom = southRoom;
    }

    public Room getEastRoom() {
        return eastRoom;
    }

    public void setEastRoom(Room eastRoom) {
        this.eastRoom = eastRoom;
    }

    public Room getWestRoom() {
        return westRoom;
    }

    public void setWestRoom(Room westRoom) {
        this.westRoom = westRoom;
    }

    public void interact() {
        interactStrategy.interact(this);
    }

    private void playWarning() {
        System.out.println(warning);
    }

    public void playWarnings() {
        System.out.print("To your north...");
        northRoom.playWarning();
        System.out.print("To your south...");
        southRoom.playWarning();
        System.out.print("To your east...");
        eastRoom.playWarning();
        System.out.print("To your west...");
        westRoom.playWarning();
    }
}
