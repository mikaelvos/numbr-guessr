public class FinalState implements GameState {

    private TabletopGame _tableTopGame;
    private int _round;

    public void setTabletop(TabletopGame tabletopGame) {
        _tableTopGame = tabletopGame;
        _round = 1;
    }

    public int getRound() {
        return _round;
    }

    public void print() {
        System.out.println("Thank you for Playing.");
    }

    @Override
    public void guessNumber(int number) {
        // not used
    }
}
