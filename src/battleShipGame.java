import java.util.ArrayList;
import java.util.Objects;

public class battleShipGame {
    private gameHelper gh = new gameHelper();
    private ArrayList<battleShip> ships = new ArrayList<>(); //specifying which object the ArrayList contains (instead of <objects>)
    private int numOfGuess = 0;
    void setup() {
        System.out.println("setup is called");//////////////////////////////////////////////////////////
        battleShip Bismarck = new battleShip(); //Start creating ships (by hand which is kinda ass, will change later)
        Bismarck.setName("Bismarck");
        ships.add(Bismarck);

        battleShip Yamato = new battleShip();
        Yamato.setName("Yamato");
        ships.add(Yamato);

        battleShip Dreadnaught = new battleShip();
        Dreadnaught.setName("Dreadnaught");
        ships.add(Dreadnaught);
        System.out.println(ships.size());
        System.out.println("Reached here");//////////////////////////////////////////////////////////////

        for (battleShip shipsToPlace : ships) {
            System.out.println("Placing ship: " + shipsToPlace.getName());
            try {
                ArrayList<String> newPosition = gh.placeShips(3);
                shipsToPlace.setPositionCells(newPosition);
            } catch (Exception e) {
                System.out.println("Error placing ship " + shipsToPlace.getName() + ": " + e.getMessage());
            }
        }
        System.out.println("Reached here");
        System.out.println("Welcome to battleship, the board is 7x7 and annotated A1 to G7. When your turn, guess which slots contain ships.");
        System.out.println("If you miss/hit/kill the ships, the corresponding message will display.");
        System.out.println("There are 3 1x3 ships. Good luck commander!");
        }
    private void startGame() {
        while (!ships.isEmpty()) {
            String guess = gh.getUserInput("Your turn, commander. Make a guess.");
            checkUserGuess(guess);
        }
        finishGame();
    }
    private void checkUserGuess (String guess) {
        numOfGuess++;
        String result = "miss";
        for (battleShip battleShipTest : ships) {
            result = battleShipTest.checkYourself(guess);
            if (Objects.equals(result, "hit")) {
                break;
            }
            if (Objects.equals(result, "kill")) {
                ships.remove(battleShipTest);
                break;
            }
    }
        System.out.println(result);
    }
    private void finishGame () {
        System.out.println("You took like " + numOfGuess + " commander. What a dumb ass");
    }
    public static void main (String[] args) {
        System.out.println("main is running");
        battleShipGame newGame = new battleShipGame();
        newGame.setup();
        newGame.startGame();
    }
}

