//Sophia Liao
//APCSA
//11-14-2026

import java.util.Scanner;

public class StringAlgos {

    public static void main(String[] args) {
        mysteryMethod();
        removeEveryOther();
        removeVowels();
        dyslexia();
        anagram();
        zip();
        removeAll();
    }

    /**
     * Provided as an example of a string algorithm. There's nothing to do for this method.
     */
    public static void mysteryMethod() {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a String: ");
        String input = sc.nextLine();

        int count = 0;
        boolean hasPattern = false;

        for (int i = 0; i < input.length(); i++) {
            if (input.substring(i, i + 1).equals("a")) {
                count++;
                if (count == 3) {
                    hasPattern = true;
                }
            } else {
                count = 0;
            }
        }

        if (hasPattern) {
            System.out.println("Your input contained three or more consecutive \"a\"s");
        } else {
            System.out.println("Your input did not contain three or more consecutive \"a\"s");
        }
    }

    public static void removeEveryOther() {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a String: ");
        String input = sc.nextLine();

        for (int i = 0; i < input.length(); i+=2) {
            System.out.println(input.substring(i,i+1));
        }
    }

    public static void removeVowels() {
        Scanner sc = new Scanner(System.in);
        //when you can't be bothered to add "A"... lol
        System.out.println("Enter a lowercase string: ");
        String input = sc.nextLine();
        String result = "";

        for (int i = 0; i < input.length(); i++) {
            if (!(input.substring(i, i + 1).equals("a") || input.substring(i, i + 1).equals("e") || input.substring(i, i + 1).equals("i")
                    || input.substring(i, i + 1).equals("o") || input.substring(i, i + 1).equals("u"))) {
                result += input.substring(i, i + 1);
            }
        } System.out.println(result);
    }

    public static void dyslexia() {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a String: ");
        String input = sc.nextLine();

        String result = "";
        String letters = "dbpq";

        for (int i = 0; i < input.length(); i++) {
            String letter = input.substring(i, i + 1);

            if (letter.equals("d") || letter.equals("b") ||
                    letter.equals("p") || letter.equals("q")) {
                int random = (int)(Math.random() * 4);
                result += letters.substring(random, random + 1);

            } else {
                result += letter;
            }
        }

        System.out.println(result);
    }

    public static void anagram() {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter first String: ");
        String first = sc.nextLine();
        System.out.println("Enter second String: ");
        String second = sc.nextLine();

        String a = "";
        String b = "";

        for (int i = 0; i < first.length(); i++) {
            String letter = first.substring(i, i + 1);
            if (!letter.equals(" ")) {
                a += letter;
            }
        }

        for (int i = 0; i < second.length(); i++) {
            String letter = second.substring(i, i + 1);
            if (!letter.equals(" ")) {
                b += letter;
            }
        }

        boolean isAnagram = true;

        if (a.length() != b.length()) {
            isAnagram = false;
        } else {
            for (int i = 0; i < a.length(); i++) {
                String letter = a.substring(i, i + 1);
                int position = b.indexOf(letter);

                if (position == -1) {
                    isAnagram = false;
                }

                b = b.substring(0, position) + b.substring(position + 1);
                break;
            }
        }

        if (isAnagram) {
            System.out.println("They are anagrams!");
        } else {
            System.out.println("They are not anagrams.");
        }
    }

    public static void zip() {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter first String: ");
        String first = sc.nextLine();
        System.out.println("Enter second String same length as the first: ");
        String second = sc.nextLine();

        String result = "";

        if (first.length() == second.length()) {
            for (int i = 0; i < first.length(); i++) {
                result += first.substring(i, i + 1);
                result += second.substring(i, i + 1);
            }
            System.out.println(result);
        } else {
            System.out.println("you can't do that");
        }
    }

    public static void removeAll () {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter first String: ");
        String first = sc.nextLine();
        System.out.println("Enter String to remove: ");
        String second = sc.nextLine();

        if (second.length() == 0) {
            System.out.println(first);
            return;
        }

        while (first.indexOf(second) != -1) {
            int position = first.indexOf(second);
            first = first.substring(0, position) + first.substring(position + second.length());
        }
        System.out.println(first);
    }
}
