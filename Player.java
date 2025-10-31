import java.util.Scanner;

//Main player class
public class Player {
    //Instance variables to store the name, score, and whether they're an AI
    private String name;
    private int score;
    private boolean isComputer;
    

    //Constructor to initialize the variables
    public Player (String name, boolean isComputer) {
        this.name = name;
        this.isComputer = isComputer;
        this.score = 0;
    }

    //Handles taking a turn logic
    public int takeTurn()
    {
        //Makes the AI take the move, or asks the user for a move.
        //The factors that lead to winning is both the pile size and who goes first; you must be able to move your opponent
        //to a "losing number" (2^x - 1) to win.

        if (isComputer)
        {
            //Finds the largest "losing number" (2^x - 1) that's still smaller than number of game pieces.
            //We want our opponent to land on this number, so that we can bring them to the next losing number, until they lose.

            //Finds the losing number
            int losingNum = 1;
            while ((losingNum * 2 + 1) < Board.getNumPieces()) {
                losingNum = losingNum * 2 + 1;
            }

            //Calculate the number of pieces to remove for this move
            int move = Board.getNumPieces() - losingNum;
            int maxRemove = Math.max(1, Board.getNumPieces() / 2);

            //Checks that the move is valid
            if (move >= 1 && move <= maxRemove) {
                System.out.println("The AI takes " + move + " pieces.");
                return move;
            }
            
            //If there is no valid/winning move, take 1 piece by default.
            System.out.println("The AI takes " + 1 + " pieces.");
            return 1;
        }
        else
        {
            //Asks the user for an input
            Scanner sc = new Scanner(System.in);

            System.out.println(name + ", input your move (can't take more than half!):");
            
            //Repeatedly until their move is valid
            int input;
            for (input = sc.nextInt(); !(input > 0 && (input <= Board.getNumPieces() / 2) || input == 1); input = sc.nextInt())
            {
                System.out.println("Enter a valid move! Must take at least 1 and no more than half.");
            }

            //Returns the move
            return input;
        }
    }

    //Getter method to get the player's name
    public String getName() {
        return name;
    }

    //Getter method to get the player's score
    public int getScore()
    {
        return score;
    }

    //Setter method to increase the score
    public void incrScore()
    {
        score++;
    }

    //Getter method to check if the player is a computer
    public boolean isComputer() {
        return isComputer;
    }
}
