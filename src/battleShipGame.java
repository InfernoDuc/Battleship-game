import java.util.ArrayList;
import java.util.Objects;

public class battleShipGame {
    private gameHelper gh = new gameHelper();
    private ArrayList<battleShip> ships; //specifying which object the ArrayList contains (instead of <objects>)
    private int numOfGuess = 0;
    void gameStart (String[] args) {
            battleShip Bismarck = new battleShip(); //Start creating ships (by hand which is kinda ass, will change later)
            Bismarck.setName("Bismarck");
            ships.add(Bismarck);

            battleShip Yamato = new battleShip();
            Yamato.setName("Yamato");
            ships.add(Yamato);

            battleShip Dreadnaught = new battleShip();
            Dreadnaught.setName("Dreadnaught");
            ships.add(Dreadnaught);

            int randNum = (int) (Math.random()*5 + 1);
            int [] positionCells = {randNum, randNum+1, randNum+2};
            simple.setPositionCells(positionCells);
            boolean isAlive = true;

            while (isAlive) {
                String guess = gh.getUserInput("Enter a guess");
                String result = simple.checkYourself(guess);
                numOfGuess++;
                if (result == "kill!") {
                    isAlive = false;
                    System.out.print("You took " + numOfGuess);
                }
            }
        }
    }

class battleShip {
    private String name;
    private ArrayList<String> positionCells;
    public void setName (String n) {name = n;}
    public void setPositionCells (ArrayList<String> p) { positionCells = p;}
    public String checkYourself(String userInput) {
        String result = "miss";
        int index = positionCells.indexOf(userInput);
        if (index > 0) {
            positionCells.remove(index);
            result = "hit";
            if (positionCells.isEmpty()) {
                result = "kill";
            }
        }
        System.out.println(result);
        return result;
    }

}