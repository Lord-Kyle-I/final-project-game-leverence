package leverencek.rooms;

import leverencek.strategies.TreasureStrategy;

public class TreasureRoom extends Room {
    public TreasureRoom(String warning) {
        super(warning);
        setInteractStrategy(new TreasureStrategy());
    }
}
