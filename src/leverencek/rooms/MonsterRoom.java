package leverencek.rooms;

import leverencek.strategies.MonsterStrategy;

public class MonsterRoom extends Room {
    public MonsterRoom() {
        setInteractStrategy(new MonsterStrategy());
    }
}
