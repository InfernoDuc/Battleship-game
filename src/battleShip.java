import java.util.ArrayList;

public class battleShip {
    private String name;
    private ArrayList<String> positionCells;
    public void setName (String n) {name = n;}
    public String getName () {
        return name;
    }
    public void setPositionCells (ArrayList<String> p) { positionCells = p;}
    public String checkYourself(String userInput) {
        String result = "miss";
        int index = positionCells.indexOf(userInput);
        if (index >= 0) {
            positionCells.remove(index);
            result = "hit";
            if (positionCells.isEmpty()) {
                result = "kill";
            }
        }
        return result;
    }

}
