
import java.util.Scanner;
import java.util.Random;

public class NumberGuessingGame {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Random rand = new Random();

        String play = "yes";

        while (play.equalsIgnoreCase("yes")) {

            int randNum = rand.nextInt(100) + 1;
            int guess = -1;
            int tries = 0;

            while (guess != randNum) {

                System.out.print("Guess a number between 1 and 100: ");
                guess = sc.nextInt();
                tries++;

                if (guess == randNum) {
                    System.out.println("Awesome! You guessed the number!");
                    System.out.println("It took you " + tries + " guesses!");

                } else if (guess > randNum) {
                    System.out.println("Your guess is too high, try again.");

                } else {
                    System.out.println("Your guess is too low, try again.");
                }
            }

            System.out.print("Would you like to play again? Yes or No: ");
            play = sc.next();
        }

        sc.close();
        System.out.println("Thanks for playing!");
    }
}
