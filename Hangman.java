import java.util.*;

public class Hangman {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            // Words list
            String words[] = {"java", "computer", "programming", "student"};
            String word = words[(int)(Math.random() * words.length)];

            char guessed[] = new char[word.length()];
            Arrays.fill(guessed, '_');

            int attempts = 6;

            while (attempts > 0) {
                System.out.print("\nWord: ");
                for (char c : guessed)
                    System.out.print(c + " ");

                System.out.print("\nEnter a letter: ");
                char ch = sc.next().charAt(0);

                boolean found = false;

                for (int i = 0; i < word.length(); i++) {
                    if (word.charAt(i) == ch) {
                        guessed[i] = ch;
                        found = true;
                    }
                }

                if (!found) {
                    attempts--;
                    System.out.println("Wrong guess! Attempts left: " + attempts);
                }

                // check win
                if (String.valueOf(guessed).equals(word)) {
                    System.out.println("\nYou won! Word: " + word);
                    return;
                }
            }

            System.out.println("\nGame Over! Word was: " + word);
        }
     
    }
}