import java.util.*;
public class Tic_Toc_Toe_Game{
    static String[] board;
    static String turn;

    static String checkWinner(){
        for(int a=0; a<8; a++){
            String line = null;
            //check for the combinations of winning
            switch (a) {
                case 0:
                    line = board[0]+ board[1]+board[2];                    
                    break;
                case 1:
                    line = board[3]+ board[4]+board[6];                    
                    break;
                case 2:
                    line = board[6]+ board[7]+board[8];                    
                    break;
                case 3:
                    line = board[0]+ board[3]+board[6];                    
                    break;
                case 4:
                    line = board[1]+ board[4]+board[7];                    
                    break;
                case 5:
                    line = board[3]+ board[5]+board[8];                    
                    break;
                case 6:
                    line = board[0]+ board[4]+board[8];                    
                    break;
                case 7:
                    line = board[2]+ board[4]+board[6];                    
                    break;
            }
            //For X as Winner
            if(line.equals("XXX"))
                return "X";
            //For O as winner
            else if(line.equals("OOO"))
                return "O";

        }

        //For Draw or next move
        for(int a=0; a<9; a++){
            if(Arrays.asList(board).contains(String.valueOf(a+1)))
                break;
            else if(a==8)
                return "Draw";
        }
        System.out.println(turn + "'s turn; enter a slot number to place " + turn + " in:");
        return null;
    }
    static void printBoard()
    {
        System.out.println("|---|---|---|");
        System.out.println("| "+board[0]+" | "+board[1]+" | "+board[2]+" |");
        System.out.println("|---|---|---|");
        System.out.println("| "+board[3]+" | "+board[4]+" | "+board[5]+" |");
        System.out.println("|---|---|---|");
        System.out.println("| "+board[6]+" | "+board[7]+" | "+board[8]+" |");
        System.out.println("|---|---|---|");
    }
    public static void main(String[] args) {
        Scanner inputvalue = new Scanner(System.in);
        board = new String[9];
        turn = "X";
        String winner = null;

        //insert slot values into the board
        for(int a=0; a<9; a++){
            board[a]= String.valueOf(a+1);
        }

        System.out.println("---Welcome to 3X3 Tic Toc Toe Game---");
        printBoard();
        System.out.println("X will play first. Enter a slot number to place X in:");

        while(winner == null){
            int numinput;
            try {
            numinput = inputvalue.nextInt();

            //check the number range
            if(!(numinput>=0 && numinput<=9))
            {
                System.out.println("The slot number is invalid; re-enter a valid slot number:");
                continue;
            }
            //check if the slot is available
            if(board[numinput-1].equals(String.valueOf(numinput))){
                board[numinput-1] = turn;

                //toggle the turn
                turn = turn.equals("X")?"O":"X";
                printBoard();
                winner=checkWinner();
            }else
                System.out.println("Slot is already taken; re-enter the slot number:");
            } catch (InputMismatchException e) {
                System.out.println("Invalid input; Re-enter a valid slot number: ");
                inputvalue.nextLine();
            }
        }
        if(winner.equalsIgnoreCase("Draw")){
            System.out.println("It's a draw! Thanks for playing.");
        }
        else{
            System.out.println("Congratulations! " + winner + "'s have won! Thanks for playing!");
        }
        inputvalue.close();
    }
}