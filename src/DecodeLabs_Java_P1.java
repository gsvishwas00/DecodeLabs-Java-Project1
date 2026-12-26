import java.util.Random;
import java.util.Scanner;
import java.util.InputMismatchException;

public class DecodeLabs_Java_P1 {

    static Scanner sc = new Scanner(System.in);
    static Random random = new Random();

    static final int MAX_ATTEMPTS = 7;

    public static int generateNumber() {
        return random.nextInt(100) + 1;
    }

    public static int getValidGuess() {

        while (true) {
            try {
                System.out.print("Enter your guess: ");
                int guess = sc.nextInt();

                if (guess < 1 || guess > 100) {
                    System.out.println(
                            "Enter a number between 1 and 100!"
                    );
                    continue;
                }

                return guess;

            } catch (InputMismatchException e) {
                System.out.println("Numbers only! Try again.");
                sc.next();
            }
        }
    }

    public static int calculateScore(int attempts) {
        return (MAX_ATTEMPTS - attempts + 1) * 10;
    }

    public static int playGame() {

        int secretNumber = generateNumber();
        int attempts = 0;

        System.out.println("\n===== NUMBER GUESSING GAME =====");
        System.out.println("Guess a number between 1 and 100");
        System.out.println("You have 7 attempts!");

        while (attempts < MAX_ATTEMPTS) {

            int guess = getValidGuess();
            attempts++;

            if (guess > secretNumber) {
                System.out.println("Too High!");
            }
            else if (guess < secretNumber) {
                System.out.println("Too Low!");
            }
            else {
                System.out.println("Congratulations! You Won!");

                int points = calculateScore(attempts);

                System.out.println("Attempts: " + attempts);
                System.out.println("Points: " + points);

                return points;
            }
        }

        System.out.println("\nGame Over!");
        System.out.println("Correct number: " + secretNumber);

        return 0;
    }

    public static void main(String[] args) {

        int totalScore = 0;
        String playAgain;

        do {

            totalScore += playGame();

            System.out.println("Total Score: " + totalScore);

            System.out.print("Play Again? (Y/N): ");
            playAgain = sc.next();

        } while (playAgain.equalsIgnoreCase("Y"));

        System.out.println("\nThanks for playing!");
        System.out.println("Final Score: " + totalScore);

        sc.close();
    }
}