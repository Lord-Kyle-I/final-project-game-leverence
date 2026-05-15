package test;

import leverencek.GameManager;
import leverencek.factories.RoomFactory;
import leverencek.strategies.InteractStrategy;
import org.junit.jupiter.api.BeforeEach;

import static org.junit.jupiter.api.Assertions.*;

public class GameTest {

    @org.junit.jupiter.api.Test
    void gameManagerTest() {
        GameManager gameManager = GameManager.getInstance();
        assertNotNull(gameManager);
    }

}
