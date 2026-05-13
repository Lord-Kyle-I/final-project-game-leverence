package leverencek.rooms;

import leverencek.strategies.EmptyStrategy;

public class EmptyRoom extends Room{
    public EmptyRoom(String warning) {
        super(warning);
        setInteractStrategy(new EmptyStrategy());
    }
}
