//Sophia Liao
//12/01/2026
//APCSA

/*
 * Activity 2.2.2
 * 
 * A Player class the PhraseSolverGame
 */
import java.util.Scanner;

public class Player {
  /* your code here - attributes */
  private String name;
  private int points;

  /* your code here - constructor(s) */
    public Player() {
      name = "";
      points = 0;
    }

    public Player(String inputName) {
        name = inputName;
        points = 0;
        System.out.println("Hello " + name + "! My name is Sophia and I will be torturing you today :)");

    }

  /* your code here - accessor(s) */

    public int getPoints() {
        return points;
    }

    public String getName() {
        return name;
    }

  /* your code here - mutator(s) */

    public void setPoints(int inputPoints) {
        points = inputPoints;
    }

    public void setName(String inputName) {
        name = inputName;
    }
}
