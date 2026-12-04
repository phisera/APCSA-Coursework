//Sophia Liao
//12/01/2026
//APCSA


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
  private Scanner input = new Scanner(System.in);

  /* your code here - constructor(s) */
  public Game() {
    System.out.println("Enter Player 1's name:");
    player1 = new Player(input.nextLine());

    System.out.println("Enter Player 2's name:");
    player2 = new Player(input.nextLine());

    puzzle = new Puzzle();
    solved = false;
  }

  /**
   * Do not modify this (main) method!
   */
  public static void main(String[] args) {
    Game p = new Game();
    p.play();
  }

  public void play() {
    boolean solved = false;
    int currentPlayer = 1;

    while (!solved) {
      Player player;

      if (currentPlayer == 1) {
        player = player1;
      } else {
        player = player2;
      }

      System.out.println("Current player: " + player.getName());
      System.out.println(puzzle.getSolvedPhrase());
      System.out.println("Letter value: " + puzzle.getLetterValue());

      System.out.print("Enter your guess: ");
      String guess = input.nextLine().toLowerCase().trim();

      if (puzzle.isSolved(guess)) {
        solved = true;
        System.out.println(player.getName() + " survives :)!");
      } else if (guess.length() == 1 && puzzle.guessLetter(guess)) {
        player.setPoints(player.getPoints() + puzzle.getLetterValue());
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

      puzzle.setLetterValue();
    }
  }
}
