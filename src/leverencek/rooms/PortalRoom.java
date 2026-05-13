package leverencek.rooms;

import leverencek.strategies.PortalStrategy;

import java.util.Random;

public class PortalRoom extends Room {
    public PortalRoom(String warning, Random random) {
        super(warning);
        setInteractStrategy(new PortalStrategy(random));
    }
}
