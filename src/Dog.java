import java.io.*;
public class Dog {
    public static void main (String[] args) {
        System.out.println("Skibidi");
        System.out.println("Toilet");
        int x = 10;
        int y = x*10;
        String name = "John";
        for (int t =0; t < 10; t = t+1 ) {
            System.out.print(t);
        }
        while (x<20) {x = x+1;}
        if (x>10 & name.equals("John")) //Notice the goofy ass syntax
            { System.out.println("I will cut your balls");}
    }}
class racistDog {
        private int age;
        private String name;
        private int racismLevel;
        public void setAge (int a) { age = a;} //This is called a setter
        public void setName (String n) { name = n;}
        public void setRacismLevel (int r) {racismLevel = r;}
        public int getAge () {return age;} //This is called a getter
        public String getName() {return name;}
        public int getRacismLevel () {return racismLevel;}
        void bark() {
            System.out.print(name + " hate minorities " + racismLevel + " thousands");
        }
   }


class whatIsThis {
    public static void baller (String[] args) {
        String[] ballers = {"you", "me", "balls" }; //declaring an array of strings
        int lengthOfBallers = ballers.length;
        int randomInt = (int) (Math.random() *  lengthOfBallers);
        System.out.print(ballers[randomInt]);

    }

}
class dogAdoptionCenter {
    public static void main(String[] args) {
        racistDog dog = new racistDog();
        dog.setName("snow");
        dog.setAge(10);
        dog.setRacismLevel(10);
        dog.bark();
    }
}
class arrayOfReferences {
    public static void main(String[] args) {
        racistDog[] ls;
        ls = new racistDog[3];
        ls[0] = new racistDog();
        ls[0].setName("George");
        ls[0].bark();
        }
    }



class simpleDotComTest {
    public static void main (String[] args) {
        simpleDotCom game = new simpleDotCom();
        int [] positionCells = {2,3,4};
        game.setPositionCells(positionCells);
        String userGuess = "4";
        game.checkYourself(userGuess);
    }
}





