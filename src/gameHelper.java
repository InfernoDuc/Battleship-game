import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class gameHelper {
    public String getUserInput(String prompt) {
        String inputLine = null;
        System.out.println(prompt + "");
        try{
            BufferedReader is = new BufferedReader(
                    new InputStreamReader(System.in));
            inputLine = is.readLine();
            if (inputLine.isEmpty()) {return null;}
        }
        catch (IOException e) {
            System.out.println("IOException" + e);

        }
        return inputLine;
    }
}

class simpleDotComGame {
    public static void main (String[] args) {
        int numOfGuess = 0;
        gameHelper gm = new gameHelper();
        simpleDotCom simple = new simpleDotCom();
        int randNum = (int) (Math.random()*5);
        int [] positionCells = {randNum, randNum+1, randNum+2};
        simple.setPositionCells(positionCells);
        boolean isAlive = true;

        while (isAlive) {
            String guess = gm.getUserInput("Enter a guess");
            String result = simple.checkYourself(guess);
            numOfGuess++;
            if (result == "kill!") {
                isAlive = false;
                System.out.print("You took " + numOfGuess);
            }
        }


    }
}

class simpleDotCom {
    private int hitCount = 0;
    public void setHitCounts (int s) {
        hitCount = s;
    }
    private int [] positionCells;
    public void setPositionCells (int[] p) { positionCells = p;}
    public String checkYourself(String userInput) {
        String result = "miss";
        int guess = Integer.parseInt(userInput);
        for (int position : positionCells) {
            if (guess == position & hitCount < positionCells.length) {
                hitCount++;
                result = "hit";
                break;
            }
        }

        if  (hitCount == positionCells.length) {
            result = "kill!";
        }
        System.out.println(result);
        return result;
    }

}