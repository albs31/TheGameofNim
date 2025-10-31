//Main board class
public class Board
{
    //Class variable to store the number of pieces
    private static int pieces;

    //Class setter to set pieces to a random number
    public static void populate()
    {
        pieces = (int) (Math.random() * (40 + 1)) + 10;
    }

    //Class getter to get the number of pieces
    public static int getNumPieces()
    {
        return pieces;
    }

    //Class setter to remove a number of pieces
    public static void removePieces(int p)
    {
        pieces -= p;
    }
}