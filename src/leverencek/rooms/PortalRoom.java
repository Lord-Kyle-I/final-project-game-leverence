package leverencek.rooms;

import leverencek.strategies.PortalStrategy;

public class PortalRoom extends Room {
    public PortalRoom() {
        setInteractStrategy(new PortalStrategy());
    }
}
