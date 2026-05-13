package leverencek.rooms;

import leverencek.strategies.SwordStrategy;

public class SwordRoom extends Room {
    public SwordRoom(String warning) {
        super(warning);
        setInteractStrategy(new SwordStrategy());
    }
}
