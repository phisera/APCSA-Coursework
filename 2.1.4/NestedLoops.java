//Sophia Liao
//APCSA
//11-17-2026

public class NestedLoops {
    public static void main(String[] args) {
        countDown();
        hasDuplicates("yesletsduplicatechildren");
        longestStreak("eatingchildren");
        triangle();
        border();
        sides();
        border();
        sides();
        border();
        triangle();
        letterFrequencies("hmmmtasteskindarotten");
    }

    public static void countDown() {
        for (int i = 5; i > 0; i--) {
            for (int j = 1; j <= i; j++) {
                System.out.print(j);
            }
            System.out.println();
        }
    }


    public static void hasDuplicates(String input) {
        boolean hasDuplicate = false;

        for (int i = 0; i < input.length(); i++) {
            for (int j = i + 1; j < input.length(); j++) {
                if (input.substring(i, i + 1).equals(input.substring(j, j + 1))) {
                    hasDuplicate = true;
                }
            }
        }

        System.out.println(hasDuplicate);
    }


    public static void longestStreak(String input) {
        int currentStreak = 1;
        int longestStreak = 1;

        for (int i = 1; i < input.length(); i++) {
            if (input.substring(i, i + 1).equals(input.substring(i - 1, i))) {
                currentStreak++;
            } else {
                currentStreak = 1;
            }

            if (currentStreak > longestStreak) {
                longestStreak = currentStreak;
            }
        }

        System.out.println(longestStreak);
    }

    public static void triangle() {
        for (int i = 0; i < 4; i++) {

            for (int j = 0; j < 3 - i; j++) {
                System.out.print(" ");
            }

            System.out.print("/");

            for (int j = 0; j < i * 2; j++) {
                System.out.print(" ");
            }

            System.out.print("\\");
            System.out.println();
        }
    }

    public static void border() {
        System.out.print("+");

        for (int i = 0; i < 8; i++) {
            System.out.print("-");
        }

        System.out.print("+");
        System.out.println();
    }

    public static void sides() {
        for (int i = 0; i < 3; i++) {
            System.out.print("|");

            for (int j = 0; j < 8; j++) {
                System.out.print(" ");
            }

            System.out.print("|");
            System.out.println();
        }
    }


    public static void letterFrequencies(String input) {
        System.out.println("Letter frequencies in '" + input + "'");

        String alphabet = "abcdefghijklmnopqrstuvwxyz";

        for (int i = 0; i < alphabet.length(); i++) {
            String letter = alphabet.substring(i, i + 1);
            int count = 0;

            for (int j = 0; j < input.length(); j++) {
                if (input.substring(j, j + 1).equals(letter)) {
                    count++;
                }
            }

            if (count > 0) {
                System.out.println(letter + ": " + count);
            }
        }
    }

}
