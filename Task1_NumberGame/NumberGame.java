import java.util.Random;
import java.util.Scanner;

public class NumberGame {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Random random = new Random();

        int score = 0;
        boolean playAgain = true;

        System.out.println("==================================");
        System.out.println("      WELCOME TO NUMBER GAME");
        System.out.println("==================================");

        while (playAgain) {

            int number = random.nextInt(100) + 1;
            int attempts = 5;
            boolean guessedCorrectly = false;

            System.out.println("\nGuess the number between 1 and 100.");
            System.out.println("You have " + attempts + " attempts.");

            while (attempts > 0) {

                System.out.print("Enter your guess: ");
                int guess = sc.nextInt();

                if (guess == number) {
                    System.out.println("Congratulations! You guessed the correct number.");
                    guessedCorrectly = true;
                    score++;
                    break;
                } else if (guess > number) {
                    System.out.println("Too High!");
                } else {
                    System.out.println("Too Low!");
                }

                attempts--;
                System.out.println("Remaining Attempts: " + attempts);
            }

            if (!guessedCorrectly) {
                System.out.println("You Lost!");
                System.out.println("Correct Number was: " + number);
            }

            System.out.println("\nCurrent Score: " + score);

            System.out.print("\nDo you want to play again? (yes/no): ");
            String choice = sc.next();

            if (!choice.equalsIgnoreCase("yes")) {
                playAgain = false;
            }
        }

        System.out.println("\n===============================");
        System.out.println("Final Score : " + score);
        System.out.println("Thanks for Playing!");
        System.out.println("===============================");

        sc.close();
    }
}