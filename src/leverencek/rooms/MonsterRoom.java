package leverencek.rooms;

import leverencek.strategies.MonsterStrategy;

public class MonsterRoom extends Room {
    public MonsterRoom(String warning, double monsterHealth, double monsterDamageModifier, double monsterAttackPower) {
        super(warning);
        setInteractStrategy(new MonsterStrategy(monsterHealth, monsterDamageModifier, monsterAttackPower));
    }
}
