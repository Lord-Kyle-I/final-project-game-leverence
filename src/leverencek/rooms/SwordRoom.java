package leverencek.rooms;

import leverencek.strategies.SwordStrategy;

public class SwordRoom extends Room {
    public SwordRoom() {
        setInteractStrategy(new SwordStrategy());
    }
}
