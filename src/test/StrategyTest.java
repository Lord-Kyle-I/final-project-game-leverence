package test;

import leverencek.Game;
import leverencek.GameManager;
import leverencek.IOFacade;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Order;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.InputStream;
import java.net.URL;
import java.nio.file.Path;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class StrategyTest {
    File file;
    InputStream inputStream;

    //Please see Player.takeTurn() to make testing possible here

    @BeforeEach
    void beforeEach() throws FileNotFoundException {
        file = new File(Path.of("src/test/input/test.txt").toUri());
        inputStream = new FileInputStream(file);
        IOFacade.setInput(inputStream);
    }


    // Unrelated to strategies but whatev
    @org.junit.jupiter.api.Test
    void testTest() {
        assertEquals(GameManager.getInstance().getLastState().getPlayer().getName(), "Kyle");
    }

    @org.junit.jupiter.api.Test
    void normalTest() {
        GameManager.getInstance().getGame().run();
        assertEquals(GameManager.getInstance().getLastState().getPlayer().getHealth(), 95);
    }
}
