import java.util.Scanner;
import java.util.Random;

public class RockPaperScissors {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Random rand = new Random();
        boolean playAgain = true;

        System.out.println("Welcome to Rock Paper Scissors!");

        while (playAgain) {
            System.out.println("Enter your choice: Rock, Paper, or Scissors");
            String userChoice = sc.nextLine().toLowerCase();

            int computerInt = rand.nextInt(3);
            String computerChoice = "";

            if (computerInt == 0) computerChoice = "rock";
            else if (computerInt == 1) computerChoice = "paper";
            else computerChoice = "scissors";

            System.out.println("Computer choose: " + computerChoice);

            if (userChoice.equals(computerChoice)) {
                System.out.println("It's a tie!");
            } else if ((userChoice.equals("rock") && computerChoice.equals("scissors")) ||
                       (userChoice.equals("paper") && computerChoice.equals("rock")) ||
                       (userChoice.equals("scissors") && computerChoice.equals("paper"))) {
                System.out.println("You win!");
            } else {
                System.out.println("You lose!");
            }

            System.out.println("Do you want to play again? (yes/no)");
            String response = sc.nextLine().toLowerCase();
            if (!response.equals("yes")) {
                playAgain = false;
                System.out.println("Thanks for playing! Goodbye!");
            }
        }

        sc.close();
    }
}
