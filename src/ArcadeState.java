public class ArcadeState implements GameState {
    private TabletopGame _tableTopGame;
    private int _round;

    public void setTabletop(TabletopGame tabletopGame) {
        _tableTopGame = tabletopGame;
        _round = 1;
    }

    public int getRound() {
        return _round;
    }

    @Override
    public void print() {

    }

    @Override
    public void guessNumber(int number) {

        if (number == _tableTopGame.getRandomNumber()) {
            System.out.println("You win!");
            GameState finalState = new FinalState();
            finalState.setTabletop(_tableTopGame);
            _tableTopGame.changeTabletopGame(finalState);
        } else {
            if (_round < 3) {
                if (_tableTopGame.getRandomNumber() < number) {
                    System.out.println("Number too high! try again.");
                } else if (_tableTopGame.getRandomNumber() > number) {
                    System.out.println("Number too low! try again.");
                }
                _round++;
            } else {
                System.out.println("Game over...");
                GameState finalState = new FinalState();
                finalState.setTabletop(_tableTopGame);
                _tableTopGame.changeTabletopGame(finalState);
            }
        }


    }
}
