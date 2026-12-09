import java.util.Random;

public class TabletopGame {

    private GameState _currentGameState;
    private int _randomNumber;
    private int _min;
    private int _max;


    public TabletopGame(GameState initialState, int min, int max) {
        _currentGameState = initialState;
        Random random = new Random();
        _max = max;
        _min = min;
        // Call nextInt(max - min + 1) and add min to shift into range 5..15
        int randomNumber = random.nextInt(_max - _min + 1) + _min;
        _randomNumber = randomNumber;

    }

    public void setRange(int min, int max) {
        Random random = new Random();
        // Call nextInt(max - min + 1) and add min to shift into range 5..15
        int randomNumber = random.nextInt(max - min + 1) + min;
        _randomNumber = randomNumber;

        _min = min;
        _max = max;

        System.out.println("New range is: " + min + " - " + max);
    }

    public int getRandomNumber() {
        return _randomNumber;
    }

    public int getMin() {
        return _min;
    }

    public int getMax() {
        return _max;
    }

    public String getRange() {
        return "Current range is: " + getMin() + " - " + getMax();
    }

    public int getRoundNumber() {
        return _currentGameState.getRound();
    }

    public void changeTabletopGame(GameState changedState) {
        _currentGameState = changedState;
    }

    public GameState getGameState() {
        return _currentGameState;
    }

    public void printStatus() {
        this._currentGameState.print();
    }

    public void enterNumber(int number) {
        this._currentGameState.guessNumber(number);
    }

}
