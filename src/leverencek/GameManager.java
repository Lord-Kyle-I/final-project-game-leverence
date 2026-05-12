package leverencek;

public class GameManager {
    private static GameManager instance;
    private Game game;

    public static GameManager getInstance() {
        if(instance == null) {
            instance = new GameManager();
        }
        return instance;
    }

    private GameManager() {

    }

    public Game getGame() {
        return game;
    }
}
