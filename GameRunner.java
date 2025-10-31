/**
 * Project 2.2.11
 *
 * GameRunner Class for the Game of Nim 
*/

public class GameRunner
{
  public static void main(String[] args)
  {
    //Send out original welcome message
    System.out.println("Welcome to the Game of Nim!");

    //Resets the board and initializes the game
    Board.populate(); 

    Game nim = new Game(); 
    
    //Starts the game
    nim.play();
  }
}