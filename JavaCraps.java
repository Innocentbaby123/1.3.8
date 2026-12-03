/*how do you play craps?
roll two dice, and the first roll (the "come-out") either decides the game or sets a "point" number you keep rolling to hit again.

when does a player win?
you win with 7 or 11 on the first roll, or by rolling your point again before you roll a 7. (you lose with 2, 3, or 12 on the first roll, or a 7 before your point.)

what code components are needed?
you need a random number generator for the dice, variables for the sum and the point, if/else statements for win/lose checks, and a while loop to keep rolling.

where does demorgan's law apply?
it applies to the keep-rolling loop condition, where !(roll == point || roll == 7) is the same as roll != point && roll != 7.

Mr Baez the truth table is in the readme
*/
import java.util.Scanner;

public class JavaCraps {
    public static void main(String[] args) {
        
        // TODO 1: Object Creation 
        // Instantiate a new Scanner object named 'input' to read from System.in
        Scanner input = new Scanner(System.in);
        // Step 5: both sides start with $100
        int playerMoney = 100;
        int computerMoney = 100;
        // false when player quits
        boolean keepPlaying = true;
        System.out.println("🎲 Welcome to Street Craps! 🎲");
        
        // Main game loop
        while (keepPlaying && playerMoney > 0 && computerMoney > 0) {
            System.out.println("\n--- NEW ROUND ---");
            // both roll to see who is the Roller
            System.out.println("Press Enter to roll to see who is the Roler...");
            input.nextLine();
            // roll two dice
            int playerRoll = (int)(Math.random() * 6) + 1 + (int)(Math.random() * 6) + 1;
            int computerRoll = (int)(Math.random() * 6) + 1 + (int)(Math.random() * 6) + 1;
            System.out.println("You rollled a " + playerRoll + ", the Computor rolled a " + computerRoll);

            // if its a tie, roll agian
            if (playerRoll == computerRoll) {
                System.out.println("Its a tie! Roll agian.");
                input.nextLine();
                playerRoll = (int)(Math.random() * 6) + 1 + (int)(Math.random() * 6) + 1;
                computerRoll = (int)(Math.random() * 6) + 1 + (int)(Math.random() * 6) + 1;
                System.out.println("You roled a " + playerRoll + ", the Computor rolled a " + computerRoll);
            }

            // whoever rolled higher is the Roller
            String roller;
            if (playerRoll > computerRoll) {
                roller = "Player";
            } else {
                roller = "Computer";
            }
            System.out.println("The " + roller + " is the Roler!");
            // Roller sets bet, other side matches it
            // cant bet more than the poorer side has
            //min to see who is poorer, max bet = that
            int maxBet = Math.min(playerMoney, computerMoney);
            int bet;
            if (roller.equals("Player")) {
                System.out.print("Enter your bet ($1 - $" + maxBet + "): ");
                // turn text into number
                bet = input.nextInt();
                input.nextLine();
                // force player to be in max bet range
                if (bet > maxBet) {
                    bet = maxBet;
                }
                if (bet < 1) {
                    bet = 1;
                }
            } else {
                // computer picks random bet
                bet = (int)(Math.random() * maxBet) + 1;
                System.out.println("The Computor bets $" + bet + ".");
            }
            // pot is 2x bet
            System.out.println("Bet is matched. The pot is $" + (bet * 2) + ".");
            System.out.println("Press Enter to roll the Come Out roll...");
            input.nextLine();
            
            // TODO 2: Static Math Class
            // Use Math.random() to simulate rolling two 6-sided dice.
            // Remember Math.random() returns a double from 0.0 to 0.999... 
            // You must cast it to an (int) and shift the range to 1-6.
            
            // makes each dice 1 to 6
            int die1 = (int)(Math.random() * 6) + 1;
            int die2 = (int)(Math.random() * 6) + 1;
            int comeOutRoll = die1 + die2;
            System.out.println("You rolled a " + comeOutRoll);
            
            // Step 6: true if the Pass (Roller) wins
            boolean rollerWins;
            // TODO 3: If / Else If Statements
            // Write the logic to check for a Pass (7 or 11) or a Crap (2, 3, or 12)
            if (comeOutRoll == 7 || comeOutRoll == 11) {
                System.out.println("Pass! The Roler wins the come out roll!");
                rollerWins = true;
            } 
            // 2, 3, 12 = Craps
            else if (comeOutRoll == 2 || comeOutRoll == 3 || comeOutRoll == 12) {
                System.out.println("Craps! The Roler loses.");
                rollerWins = false;
            } 
            else {
                // If it's not a win or loss, it becomes the Point
                int point = comeOutRoll;
                System.out.println("The Point is now: " + point);
                
                int currentRoll = 0;
                
                // TODO 4: De Morgan's Law
                // Write a while loop condition that continues rolling as long as:
                // currentRoll is NOT the point AND currentRoll is NOT 7.
                // HINT: Use De Morgan's Law format: !(a || b) instead of (!a && !b)
                // DeMorgan: !(a or b) = !a and !b
                boolean dcondition = !(currentRoll == point || currentRoll == 7);
                    while (dcondition) {
                    System.out.println("Press Enter to roll for the point...");
                    input.nextLine(); 
                    
                    die1 = (int)(Math.random() * 6) + 1;
                    die2 = (int)(Math.random() * 6) + 1;
                    currentRoll = die1 + die2;
                    
                    System.out.println("You rolled a " + currentRoll);
                    // update check each roll
                    dcondition = !(currentRoll == point || currentRoll == 7);
                }
                
                // Check why the loop stopped to determine win or loss
                if (currentRoll == point) {
                    System.out.println("The Roler hit the point! Pass wins!");
                    rollerWins = true;
                } else {
                    System.out.println("7 Out! Crap wins.");
                    rollerWins = false;
                }
            }            
            // Pass wins go to the Roller, Crap and 7 Out wins go to the other side
            // pay winner
            if ((roller.equals("Player") && rollerWins) || (roller.equals("Computer") && !rollerWins)) {
                playerMoney = playerMoney + bet;
                computerMoney = computerMoney - bet;
                System.out.println("You win the $" + (bet * 2) + " pot!");
            } else {
                playerMoney = playerMoney - bet;
                computerMoney = computerMoney + bet;
                System.out.println("The Computor wins the $" + (bet * 2) + " pot!");
            }
            // show money
            System.out.println("Player: $" + playerMoney + " / Computor: $" + computerMoney);
            System.out.print("\nDo you want to play again? (yes/no): ");
            String response = input.nextLine();
            
            // TODO 5: String .equals() method
            // We cannot use == to compare Strings in Java because they are Objects.
            // Update the condition below to check if 'response' equals "yes".
            // .equals() checks text on if to keep playing, and if not exactly yes it set keepPlaying to false and prints a bye message.
            if (response.equals("yes")) {
                keepPlaying = true;
            } else {
                keepPlaying = false;
                System.out.println("Thanks for playing bye.");
            }
        }
        // Step 7: say if broke
        if (playerMoney <= 0) {
            System.out.println("You is broke! The Computor wins.");
        } else if (computerMoney <= 0) {
            System.out.println("The Computor is broke! You win.");
        }
        // close scanner
        input.close();
    }
}
