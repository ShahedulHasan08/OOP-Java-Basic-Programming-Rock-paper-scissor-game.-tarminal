
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        // Object creation game ar jnno
        RockPaperScissors game = new RockPaperScissors();

        Scanner scanner = new Scanner(System.in);

        
        if (game.login(scanner)) {

           
            game.playGame(scanner);

        }

        scanner.close();
    }
}
