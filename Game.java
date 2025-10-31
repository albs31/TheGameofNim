import java.util.Scanner;

//Main class for the game
public class Game {
    //Instances variables to store the players
    private Player player1;
    private Player player2;

    //Game constructor
    public Game ()
    {
        //Asks for user input, and defines the player instance variables (could be smart AI if user types "AI")
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Player 1 name (or type AI for AI):");
        String input = sc.nextLine();

        if (input.equals("AI")) player1 = new Player("AI1", true);
        else player1 = new Player(input, false);

        System.out.print("Enter Player 2 name (or type AI for AI):");
        input = sc.nextLine();

        if (input.equals("AI")) player2 = new Player("AI2", true);
        else player2 = new Player(input, false);
    }

    //Method to start playing the game
    public void play()
    {
        //Start off with a random player
        Player currentPlayer = null;
        
        int playerTurn;
        if (Math.random() < 0.5) playerTurn = 0;
        else playerTurn = 1;
        
        //Main game loop (play while pieces remain)
        while (Board.getNumPieces() > 0)
        {
            //Defines the currentPlayer to the correct player variable based on their turn
            if (playerTurn == 0) currentPlayer = player1;
            else currentPlayer = player2;

            //Output current pieces, and get user input/remove from pile
            System.out.println("Current pieces: " + Board.getNumPieces());
            
            int move = currentPlayer.takeTurn();
            Board.removePieces(move);

            //Loops between players (0 goes to 1, 1 goes to 2)
            playerTurn += 1;
            playerTurn %= 2;
        }

        //Finds the winning player
        Player winningPlayer = null;
        if (playerTurn == 0) winningPlayer = player1;
        else winningPlayer = player2; 

        //Displays ending message, increase score, and display the overall score
        System.out.println("Game over.");
        winningPlayer.incrScore();

        System.out.println(winningPlayer.getName() + " wins! +1 score. Now at " + winningPlayer.getScore() + "!");
        System.out.println(currentPlayer.getName() + " loses. Still at " + currentPlayer.getScore() + ".");

        //Reset the game if user wants to play again
        if (playAgain())
        {
            Board.populate();
            play();
        }
    }

    //Method to ask user if they want to play again
    private boolean playAgain()
    {
        Scanner sc = new Scanner(System.in);

        System.out.println("Play again? (yes/no)");
        
        //Repeatedly ask until a valid response is given 
        String playAgain = "";
        for (playAgain = sc.nextLine(); !(playAgain.equals("yes") || playAgain.equals("no")); playAgain = sc.nextLine())
        {
            System.out.println("Enter a valid response.");
        }

        //Return whether the user wants to play again
        return playAgain.equals("yes");
    }
}

