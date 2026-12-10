//Sophia Liao
//12/01/2026
//APCSA

/**
 * Activity 2.2.2
 *
 * A Game class for playing the Phrase Solver Game.
 * This is mostly responsible for the actual game play.
 */
import java.util.Scanner;

public class Game {
  // your code here - attributes
  private Player player1;
  private Player player2;
  private Puzzle puzzle;
  private boolean solved;
  private Scanner input = new Scanner(System.in);

  // your code here - constructor(s)
  /**
   * Constructs a new Game.
   */
  public Game() {
    System.out.println("Enter Player 1's name:");
    this.player1 = new Player(input.nextLine());

    System.out.println("Enter Player 2's name:");
    this.player2 = new Player(input.nextLine());

    this.puzzle = new Puzzle();
    this.solved = false;
  }

  /**
   * Starts the game.
   * @param args cmd start
   */
  public static void main(String[] args) {
    Game p = new Game();
    p.play();
  }

  /**
   * Plays the game until the puzzle is solved.
   */
  public void play() {
    boolean solved = false;
    int currentPlayer = 1;

    while (!solved) {
      Player player;

      if (currentPlayer == 1) {
        player = this.player1;
      } else {
        player = this.player2;
      }

      System.out.println("Current player: " + player.getName());
      System.out.println(this.puzzle.getSolvedPhrase());
      System.out.println("Letter value: " + this.puzzle.getLetterValue());

      System.out.print("Enter your guess: ");
      String guess = this.input.nextLine().toLowerCase().trim();

      if (this.puzzle.isSolved(guess)) {
        solved = true;
        System.out.println(player.getName() + " survives :)!");
      } else if (guess.length() == 1 && this.puzzle.guessLetter(guess)) {
        player.setPoints(player.getPoints() + this.puzzle.getLetterValue());
        System.out.println("Correct!");
        System.out.println("Points: " + player.getPoints());
      } else {
        System.out.println("Incorrect!");

        if (currentPlayer == 1) {
          currentPlayer = 2;
        } else {
          currentPlayer = 1;
        }
      }

      this.puzzle.setLetterValue();
    }
  }
}