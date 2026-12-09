
void main() {

    IO.println(String.format("Hello and welcome to NumbrGuessr!"));
    IO.println(String.format("Enter [reset] to reset and [exit] to quit."));

    InitialState init = new InitialState();

    TabletopGame tabletopGame = new TabletopGame(init, 1, 10);

    init.setTabletop(tabletopGame);

    Scanner scanner = new Scanner(System.in);
    ErrorHandler errorHandler = new ErrorHandler();
    tabletopGame.printStatus();

    if (!(tabletopGame.getGameState() instanceof InitialState)) {
        System.out.println("This is round " + tabletopGame.getRoundNumber());
    }

    while (!(tabletopGame.getGameState() instanceof FinalState)) {


        if (!(tabletopGame.getGameState() instanceof InitialState)) {
            System.out.println("Round " + tabletopGame.getRoundNumber() + ", enter a number.");
        }

        String line = scanner.nextLine();
        String numberRange = "^-[0-9]+|[0-9]+";

        if (line.matches(numberRange)) {
            int number = Integer.parseInt(line);

            if (number < tabletopGame.getMin() || number > tabletopGame.getMax()) {
                System.out.println("Number out of range. Try again");
            } else {
                tabletopGame.enterNumber(number);
            }
        } else {
            switch (line) {
                case "exit":
                    System.out.println("Exiting game...");
                    FinalState finalState = new FinalState();
                    tabletopGame.changeTabletopGame(finalState);
                    break;
                case "reset":
                    System.out.println("Restarting game...");
                    tabletopGame.changeTabletopGame(init);
                    break;
                case "arcade":
                    int arcade = 0;
                    tabletopGame.enterNumber(arcade);
                    break;
                case "infinite":
                    int infinite = 1;
                    tabletopGame.enterNumber(infinite);
                    break;
                case "getRange":
                    System.out.println(tabletopGame.getRange());
                    break;
                case "setRange":

                    System.out.println("Select a minimum");
                    line = scanner.nextLine();

                    int min = 0;
                    int max = 10;

                    if (errorHandler.checkIfNumber(line, numberRange)) {
                        min = Integer.parseInt(line);
                    }

                    System.out.println("Select a maximum");
                    line = scanner.nextLine();

                    if (errorHandler.checkIfNumber(line, numberRange)) {
                        max = Integer.parseInt(line);
                    }

                    if (errorHandler.checkIfNumber(line, numberRange)) {
                        tabletopGame.setRange(min, max);
                    }

                    break;
                default:
                    System.out.println("That is not a number or command. Try again.");
            }

        }

        tabletopGame.printStatus();


    }
}
