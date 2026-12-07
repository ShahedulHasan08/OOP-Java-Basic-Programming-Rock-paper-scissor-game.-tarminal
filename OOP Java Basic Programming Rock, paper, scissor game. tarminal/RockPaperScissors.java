
import java.util.Random;
import java.util.Scanner;

public class RockPaperScissors {

    Random random = new Random();

    // Game nejer ta neje babane
    String[] choices = {"rock", "paper", "scissors"};

    String computerChoice;
    String playerChoice;

    // Username and password loging korar jnno
    String username = "ADMIN";
    String password = "1234";

    // Login system ai khan theke suru 
    public boolean login(Scanner scanner) {

        System.out.print("Enter username: ");
        String user = scanner.nextLine();

        System.out.print("Enter password: ");
        String pass = scanner.nextLine();

        if (user.equals(username) && pass.equals(password)) {
            System.out.println("Login successful!");
            System.out.println("Welcome, " + username);
            return true;
        }
        else {
            System.out.println("Invalid username or password!");
            return false;
        }
    }

    // Computer move
    public void computerMove() {
        computerChoice = choices[random.nextInt(3)];
        System.out.println("Computer choice: " + computerChoice);
    }

    //this loop will decide who will win or lose
    public void checkWinner() {

        if (playerChoice.equals(computerChoice)) {
            System.out.println("It's a tie!");
        }
        else if ((playerChoice.equals("rock") && computerChoice.equals("scissors")) ||
                 (playerChoice.equals("paper") && computerChoice.equals("rock")) ||
                 (playerChoice.equals("scissors") && computerChoice.equals("paper"))) {

            System.out.println("You win!");
        }
        else {
            System.out.println("You lose!");
        }
    }

    // game suru 
    public void playGame(Scanner scanner) {

        String playAgain = "yes";

        do {

            System.out.print("Enter your move (rock, paper, scissors): ");
            playerChoice = scanner.nextLine().toLowerCase();

            if (!playerChoice.equals("rock") &&
                !playerChoice.equals("paper") &&
                !playerChoice.equals("scissors")) {

                System.out.println("Invalid choice!");
                continue;
            }

            computerMove();
            checkWinner();

            System.out.print("Play again (yes/no): ");
            playAgain = scanner.nextLine().toLowerCase();

        } while (playAgain.equals("yes"));

        System.out.println("Thanks for playing!");
    }

    // Main method game properly run korar jnno 
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        RockPaperScissors game = new RockPaperScissors();

        System.out.println("===== ROCK PAPER SCISSORS GAME =====");

        if (game.login(scanner)) {
            game.playGame(scanner);
        }

        scanner.close();
    }
}
