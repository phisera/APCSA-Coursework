//Sophia Liao
//12/01/2026
//APCSA

/**
 * Activity 2.2.2
 *
 * A Player class the PhraseSolverGame
 */
import java.util.Scanner;

public class Player {
    // your code here - attributes
    private String name;
    private int points;

    // your code here - constructor(s)
    /**
     * Constructs a Player with a default name and 0 points.
     */
    public Player() {
        this.name = "";
        this.points = 0;
    }

    /**
     * Constructs a Player with the given name and 0 points.
     * @param inputName the player's name
     */
    public Player(String inputName) {
        this.name = inputName;
        this.points = 0;
        System.out.println("Hello " + this.name + "! My name is Sophia and I will be torturing you today :)");
    }

    /**
     * Returns the player's points.
     * @return the player's current points
     */
    public int getPoints() {
        return this.points;
    }

    /**
     * Returns the player's name.
     * @return the player's current name
     */
    public String getName() {
        return this.name;
    }

    /**
     * Sets the player's points.
     * Precondition: inputPoints >= 0
     * Postcondition: this.points = inputPoints
     */
    public void setPoints(int inputPoints) {
        this.points = inputPoints;
    }

    /**
     * Sets the player's name.
     * Precondition: inputName != null
     * Postcondition: this.name = inputName
     */
    public void setName(String inputName) {
        this.name = inputName;
    }
}