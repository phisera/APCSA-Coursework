
/*
 * Activity 2.2.2
 *
 * A Game class for playing the Phrase Solver Game.
 * This is mostly responsible for the actual game play.
 */
import java.util.Scanner;

public class Game {
  /* your code here - attributes */
  private Player player1;
  private Player player2;
  private Puzzle puzzle;
  private boolean solved;

  /* your code here - constructor(s) */
  public Game() {
      player1 = new Player();
      player2 = new Player();
      puzzle = new Puzzle();
      solved = false;
    }

  }
  /**
   * Do not modify this (main) method!
   */
  public static void main(String[] args) {
    Game p = newGame();
    p.play();
  }

  public void play() {
    boolean solved = false;
    int currentPlayer = 1;

    Scanner input = new Scanner(System.in);

    boolean correct = true;
    while (!solved) {

      /* your code here - game logic */

      /* your code here - determine how game ends */
      solved = true;
    }
  }
}
