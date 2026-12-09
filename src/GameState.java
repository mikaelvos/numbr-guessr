public interface GameState {

    void setTabletop(TabletopGame tabletopGame);

    void print();

    void guessNumber(int number);

    int getRound() ;
}
