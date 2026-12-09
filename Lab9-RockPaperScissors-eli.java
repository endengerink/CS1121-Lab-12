/**
 * Class description.
 *
 * @author Eli Dengerink <endenger@mtu.edu>
 * @author Joshua Horton <johorton@mtu.edu>
 * @date 11/11/2026
 */

import java.util.Scanner;
import java.util.Random;

public class RockPaperScissors {

    /**
     * Method description.
     *
     * @return returnvalue win is either true or false.
     */
	public boolean rockPaperScissors() {
	    int win = -1; // Default condition to keep loop running
	    while (win == -1) {
		int movenum = -1; // Default integer representation for user move
		Scanner userin = new Scanner(System.in);
		Random r = new Random();
		int computermove = r.nextInt(3); // Generates random int between 0 and 2
		
		// Gathering user input
		System.out.println("Enter Rock, Paper, or Scissors:"); 
		String move = userin.nextLine();
		
		// Changing string into integer representation
		if (move.equals("Rock") || move.equals("rock")) {
		    movenum = 0;
		}

		else if (move.equals("Paper") || move.equals("paper")) {
		    movenum = 1;
		}
		    
		else if (move.equals("Scissors") || move.equals("scissors")) {
		    movenum = 2;
		}
		// Case for unexpected input
		else {
		    System.out.println("NOT ROCK PAPER OR SCISSORS!");
		}
		// Tie conditions
		if (movenum == computermove) {
		    win = -1;
		    System.out.println("TIE!");
		}

		// User Win conditions
		else if (movenum == 0 && computermove == 2) {
		    win = 1;
		    userin.close();
		}

		else if (movenum == 1 && computermove == 0) {
		    win = 1;
		    userin.close();
		}

		else if (movenum == 2 && computermove == 1) {
		    win = 1;
		    userin.close();
		}

		// Computer Win conditions
		else if (movenum == 2 && computermove == 0) {
		    win = 0;
		    userin.close();
		}

		else if (movenum == 0 && computermove == 1) {
		    win = 0;
		    userin.close();
		}

		else if (movenum == 1 && computermove == 2) {
		    win = 0;
		    userin.close();
		}
		// Second Tie Condition (Probably unneeded)
		else {
		    win = -1;
		}
		
	    }
	    // Return Statements
	    if (win == 1) {
		return true;
	    }
	    else if (win == 0) {
		return false;
	    }
	    else {
		return false;
	    }
	}
    
    /**
     * Method description.
     *
     * @param Asks for string input related to rock, paper, scissors and returns win or loss.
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
