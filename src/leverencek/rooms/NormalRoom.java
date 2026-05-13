package leverencek.rooms;

import leverencek.strategies.NormalStrategy;

public class NormalRoom extends Room {
    public NormalRoom(String warning, double damage) {
        super(warning);
        setInteractStrategy(new NormalStrategy(damage));
    }
}
