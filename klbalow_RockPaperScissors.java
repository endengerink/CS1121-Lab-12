import java.util.Scanner;

/**
 * Class description.
 *
 * @author Keegan Balow <klbalow@mtu.edu>
 * @author Nathen Corpin <nmcorpin@mtu.edu>
 * @date 11/11/2026
 */
public class RockPaperScissors {

    /**
     * Method that takes a user input of rock, paper, or scissors and determines the outcome of the game.
     *
     * @return true if the player wins, false if the player loses or ties.
     */
    public boolean rockPaperScissors() {
        String[] choices = {"rock", "paper", "scissors"};
        boolean redo = false;
        String userChoice;
        int computerChoice;
        Scanner scanner = new Scanner(System.in);
        do {
            redo = false;
            System.out.println("Enter your choice (Rock, Paper, or Scissors): ");
            userChoice = (scanner.next()).toLowerCase();
            computerChoice = (int) (Math.random()*3);
            System.out.println("The computer chose " + choices[computerChoice] + ".");
            if (userChoice.equals(choices[computerChoice])||!userChoice.equals("rock")&&!userChoice.equals("paper")&&!userChoice.equals("scissors")) {
                redo = true;
                System.out.println("Please try again.");
            }
        } while (redo==true);
        scanner.close();
        if ((userChoice.equals("rock") && choices[computerChoice].equals("scissors"))
            || (userChoice.equals("paper") && choices[computerChoice].equals("rock"))
            || (userChoice.equals("scissors") && choices[computerChoice].equals("paper"))) {
            return true;
        }
        return false;
    }
    
    /**
     * The main method for the program, runs RockPaperScissors then uses its output to output if the player won or lost.
     *
     * @param args unused optional arguments
     */
    public static void main(String[] args) {
        RockPaperScissors runner = new RockPaperScissors();
        if (runner.rockPaperScissors()) {
            System.out.println("You win!");
        }
        else {
            System.out.println("You lost.");
        }
    }
}
