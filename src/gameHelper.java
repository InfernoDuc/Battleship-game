import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;

public class gameHelper {
    private static final String abcdefg = "abcdefg";
    private int boardLength = 7;
    private int boardSize = 49;
    private int [] board = new int[boardSize];
    private int shipCount;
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
        return inputLine.toLowerCase(); //turns input to lowercase if it's not already.
    }
    public ArrayList<String> placeShips(int shipSize) {
        ArrayList<String> alphaCells = new ArrayList<String>();      // holds 'f6' type coords
        String[] alphacoords = new String[shipSize];                  // temporary String for concat
        String temp = null;
        int[] coords = new int[shipSize];                             // current candidate coords
        int attempts = 0;                                            // current attempts counter
        boolean success = false;                                     // flag = found a good location?
        int location = 0;                                            // current starting location
        shipCount++;                                                  // nth dot com to place
        int incr = 1;                                                // set horizontal increment
        if ( shipCount % 2 == 1) {                                   // if odd dot com (place vertically)
            incr = boardLength;                                       // set vertical increment
        }

        while (!success && attempts++ < 2000) {                       // main search loop (32)
            location = (int) (Math.random() * boardSize);             // get random starting point
            //System.out.print(" try " + location);
            int x = 0;                                               // nth position in dotcom to place
            success = true;                                          // assume success
            while (success && x < shipSize) {                         // look for adjacent unused spots
                if (board[location] == 0) {                           // if not already used
                    coords[x++] = location;                   // save location
                    location += incr;                         // try 'next' adjacent
                    if (location >= boardSize){                // out of bounds - 'bottom'
                        success = false;                      // failure
                    }
                    if (x>0 && (location % boardLength == 0)) { // out of bounds - right edge
                        success = false;                      // failure
                    }}
                else {
                        // System.out.print(" used " + location);
                        success = false;                      // found already used location, failure
                    }

            }
}
// end while

        int x = 0;                   // turn location into alpha coords
        int row = 0;
        int column = 0;
// System.out.println("\n7");
        while (x < shipSize) {
            board[coords[x]] = 1;                          // mark master grid pts. as 'used'
            row = (int) (coords[x] / boardLength);         // get row value
            column = coords[x] % boardLength;              // get numeric column value
            temp = String.valueOf(abcdefg.charAt(column)); // convert to alpha
            alphaCells.add(temp.concat(Integer.toString(row)));
            x++;
                // System.out.print(" coord " + x + " = " + alphaCells.get(x-1));
            }

// System.out.println("\n");

            return alphaCells;
    }
}


