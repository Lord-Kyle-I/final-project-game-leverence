package leverencek;

public class GameManager {
    private static GameManager instance;
    private Game game;
    private Game lastState;

    public static GameManager getInstance() {
        if(instance == null) {
            instance = new GameManager();
        }
        return instance;
    }

    private GameManager() {
        game = new Game();
    }

    public Game getGame() {
        return game;
    }

    public void setGame(Game game) {
        this.game = game;
    }

    public Game getLastState() {
        return lastState;
    }

    public void setLastState(Game lastState) {
        this.lastState = lastState;
    }
}
