package leverencek.rooms;

import leverencek.strategies.NormalStrategy;

public class NormalRoom extends Room {
    public NormalRoom() {
        setInteractStrategy(new NormalStrategy());
    }
}
