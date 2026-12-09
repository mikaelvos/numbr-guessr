public class InitialState implements GameState {

    private TabletopGame _tableTopGame;
    private int _round;

    public void setTabletop(TabletopGame tabletopGame) {
        _tableTopGame = tabletopGame;
        _round = 0;
    }

    public int getRound() {
        return _round;
    }

    @Override
    public void print() {
        System.out.println("Welcome to the Table.");
        if (_tableTopGame instanceof TabletopGame) {
            System.out.println(_tableTopGame.getRange());
        }
        System.out.println("Enter [arcade] or [infinite] to choose your mode.");
    }

    @Override
    public void guessNumber(int number) {
        Boolean bool = false;
        if (number == 1) {
            bool = true;
        }
        pickGameMode(bool);
    }

    public void pickGameMode(Boolean bool) {

        if (bool) {
            GameState infiniteState = new InfiniteState();
            infiniteState.setTabletop(_tableTopGame);
            _tableTopGame.changeTabletopGame(infiniteState);
            System.out.println("You chose Infinite Mode");
        } else {
            GameState arcadeState = new ArcadeState();
            arcadeState.setTabletop(_tableTopGame);
            _tableTopGame.changeTabletopGame(arcadeState);
            System.out.println("You chose Arcade Mode");
        }

    }

}
