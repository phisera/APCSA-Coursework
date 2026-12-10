//Sophia Liao
//12/01/2026
//APCSA

/**
 * Activity 2.2.2
 *
 * A Puzzle class for playing the Phrase Solver Game.
 * This is mostly responsible for handling the secret phrase and making guesses.
 */
import java.util.Scanner;
import java.io.File;

public class Puzzle {
  private String solvedPhrase = "";
  private String phrase;
  private int currentLetterValue;

  // your code here - constructor(s)
  /**
   * Constructs a new Puzzle with a randomly selected phrase.
   */
  public Puzzle() {
    this.phrase = loadPhrase();
    setLetterValue();
  }

  // your code here - accessor(s)

  /**
   * Returns the solved phrase.
   * @return the current solved phrase
   */
  public String getSolvedPhrase() {
    return this.solvedPhrase;
  }

  /**
   * Returns the current letter value.
   * @return the current letter value
   */
  public int getLetterValue() {
    return this.currentLetterValue;
  }

  // your code here - mutator(s)


  /**
   * Sets the letter value to a random amount.
   * Postcondition: currentLetterValue is assigned a random value between 100 and 1000.
   */
  public void setLetterValue() {
    int randomInt = (int) ((Math.random() * 10) + 1) * 100;
    this.currentLetterValue = randomInt;
  }

  /**
   * Checks whether the guess matches the secret phrase.
   * Precondition: guess != null
   * @return true if the guess matches the phrase; otherwise, false
   */
  public boolean isSolved(String guess) {
    if (this.phrase.equals(guess)) {
      return true;
    }
    return false;
  }

  /**
   * Loads a randomly selected phrase from phrases.txt.
   * @return the randomly selected phrase
   */
  private String loadPhrase() {
    String tempPhrase = "";

    int numOfLines = 0;
    try {
      Scanner sc = new Scanner(new File("/Users/sophialiao/APCSA Classwork/2.2.2/phrases.txt"));
      while (sc.hasNextLine()) {
        tempPhrase = sc.nextLine().trim();
        numOfLines++;
      }
    } catch (Exception e) {
      System.out.println("Error reading or parsing phrases.txt");
    }

    int randomInt = (int) ((Math.random() * numOfLines) + 1);

    try {
      int count = 0;
      Scanner sc = new Scanner(new File("/Users/sophialiao/APCSA Classwork/2.2.2/phrases.txt"));
      while (sc.hasNextLine()) {
        count++;
        String temp = sc.nextLine().trim();
        if (count == randomInt) {
          tempPhrase = temp;
        }
      }
    } catch (Exception e) {
      System.out.println("Error reading or parsing phrases.txt");
    }

    for (int i = 0; i < tempPhrase.length(); i++) {
      if (tempPhrase.substring(i, i + 1).equals(" ")) {
        this.solvedPhrase += "  ";
      } else {
        this.solvedPhrase += "_ ";
      }
    }

    return tempPhrase;
  }

  /**
   * Checks whether a guessed letter appears in the phrase and updates the solved phrase.
   * Precondition: guess != null and guess.length() == 1
   * Postcondition: solvedPhrase is updated to reveal all occurrences of the guessed letter.
   * @return true if the letter was found; otherwise, false
   */
  public boolean guessLetter(String guess) {
    boolean foundLetter = false;
    String newSolvedPhrase = "";

    for (int i = 0; i < this.phrase.length(); i++) {
      if (this.phrase.substring(i, i + 1).equals(guess)) {
        newSolvedPhrase += guess + " ";
        foundLetter = true;
      } else {
        newSolvedPhrase += this.solvedPhrase.substring(i * 2, i * 2 + 1) + " ";
      }
    }
    this.solvedPhrase = newSolvedPhrase;
    return foundLetter;
  }
}