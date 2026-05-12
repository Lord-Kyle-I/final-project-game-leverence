package leverencek.rooms;

import leverencek.strategies.TreasureStrategy;

public class TreasureRoom extends Room {
    public TreasureRoom() {
        setInteractStrategy(new TreasureStrategy());
    }
}
