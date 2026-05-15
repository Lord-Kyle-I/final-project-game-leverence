package test;

import leverencek.factories.*;
import leverencek.rooms.*;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class FactoryTest {
    RoomFactory roomFactory;

    @org.junit.jupiter.api.Test
    void monsterRoomFactoryTest() {
        roomFactory = new MonsterRoomFactory();
        assertTrue(roomFactory.createRoom() instanceof MonsterRoom);
    }

    @org.junit.jupiter.api.Test
    void normalRoomFactoryTest() {
        roomFactory = new NormalRoomFactory();
        assertTrue(roomFactory.createRoom() instanceof NormalRoom);
    }

    @org.junit.jupiter.api.Test
    void portalRoomFactoryTest() {
        roomFactory = new PortalRoomFactory();
        assertTrue(roomFactory.createRoom() instanceof PortalRoom);
    }

    @org.junit.jupiter.api.Test
    void swordRoomFactoryTest() {
        roomFactory = new SwordRoomFactory();
        assertTrue(roomFactory.createRoom() instanceof SwordRoom);
    }

    @org.junit.jupiter.api.Test
    void treasureRoomFactoryTest() {
        roomFactory = new TreasureRoomFactory();
        assertTrue(roomFactory.createRoom() instanceof TreasureRoom);
    }
}
