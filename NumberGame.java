
import java.util.Scanner;
import java.util.Random;

public class NumberGame {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Random random = new Random();

        int score = 0;
        String playAgain = "yes";

        System.out.println("Welcome to Number Guessing Game!");

        while (playAgain.equalsIgnoreCase("yes")) {

            int number = random.nextInt(100) + 1;
            int guess = 0;
            int attempts = 0;
            int maxAttempts = 5;

            System.out.println("\nGuess a number between 1 and 100.");
            System.out.println("You have 5 attempts!");

            while (guess != number && attempts < maxAttempts) {

                System.out.print("Enter your guess: ");
                guess = sc.nextInt();
                attempts++;

                if (guess < number) {
                    System.out.println("Too Low! Try again.");
                } 
                else if (guess > number) {
                    System.out.println("Too High! Try again.");
                } 
                else {
                    System.out.println("Congratulations! Correct guess!");
                    score += (maxAttempts - attempts + 1) * 10;
                }

                System.out.println("Attempts used: " + attempts);
            }

            if (guess != number) {
                System.out.println("Sorry! You used all attempts.");
                System.out.println("Correct number was: " + number);
            }

            System.out.println("Your current score: " + score);

            System.out.print("Do you want to play again? (yes/no): ");
            playAgain = sc.next();
        }

        System.out.println("\nGame Over!");
        System.out.println("Final Score: " + score);

        sc.close();
    }
}
