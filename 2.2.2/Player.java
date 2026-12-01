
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
        Scanner sc = new Scanner(System.in);
        name =  sc.nextLine();
        points = 0;
        System.out.println("Hello " + name + "My name is Sophia and I will be torturing you today :)");
    }

    public Player(String inputName) {
        name = inputName;
        points = 0;
        System.out.println("Hello " + name + "My name is Sophia and I will be torturing you today :)");

    }

  /* your code here - accessor(s) */

  /* your code here - mutator(s) */
}
