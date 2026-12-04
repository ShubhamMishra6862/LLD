import java.util.ArrayDeque;
import java.util.Queue;
import java.util.Scanner;

public class TicTacToe {
    Board board;
    ArrayDeque<Players> players;
    
    public void initializeGame(){
        board=new Board(3);

        Piece Player1Piece=new Piece(PieceType.CROSS);
        Piece Player2Piece=new Piece(PieceType.CIRCLE);

        Players player1=new Players("Player 1",Player1Piece);
        Players player2=new Players("Player 2",Player2Piece);

        players=new ArrayDeque<>();
        players.offer(player1);
        players.offer(player2);
    }

    public void startGame(){
        while(true){
            Players currentPlayer=players.poll();
           
            

            System.out.println("Current Board State:");
            board.printBoard();

            // Check if board is full
            if(board.isFull()){
                System.out.println("The game is a draw!");
                break;
            }
            
            System.out.println(currentPlayer.getName());
            System.out.println("Enter the row and column (0-2) to place your piece:");
            Scanner scanner =new Scanner(System.in);

            String input=scanner.nextLine();
            String[] parts=input.split(" ");
            int x = Integer.parseInt(parts[0]);
            int y = Integer.parseInt(parts[1]);

            boolean isAdded=board.addPiece(currentPlayer.getPiece(),x,y);

            if(!isAdded){
                System.out.println("Invalid move! Try again.");
                players.offerFirst(currentPlayer);
                continue;
            }

            players.offer(currentPlayer); 

            if(checkWin(currentPlayer.getPiece())){
                System.out.println(currentPlayer.getName()+" wins!");
                break;
            }
        }
    }

    private boolean checkWin(Piece piece) {
        PieceType pieceType = piece.getPieceType();
        Piece[][] boardState = board.getBoard();

        // Check rows
        for (int i = 0; i < 3; i++) {
            if (boardState[i][0] != null && boardState[i][0].getPieceType() == pieceType &&
                boardState[i][1] != null && boardState[i][1].getPieceType() == pieceType &&
                boardState[i][2] != null && boardState[i][2].getPieceType() == pieceType) {
                return true;
            }
        }

        // Check columns
        for (int j = 0; j < 3; j++) {
            if (boardState[0][j] != null && boardState[0][j].getPieceType() == pieceType &&
                boardState[1][j] != null && boardState[1][j].getPieceType() == pieceType &&
                boardState[2][j] != null && boardState[2][j].getPieceType() == pieceType) {
                return true;
            }
        }

        // Check diagonals
        if (boardState[0][0] != null && boardState[0][0].getPieceType() == pieceType &&
            boardState[1][1] != null && boardState[1][1].getPieceType() == pieceType &&
            boardState[2][2] != null && boardState[2][2].getPieceType() == pieceType) {
            return true;
        }

        if (boardState[0][2] != null && boardState[0][2].getPieceType() == pieceType &&
            boardState[1][1] != null && boardState[1][1].getPieceType() == pieceType &&
            boardState[2][0] != null && boardState[2][0].getPieceType() == pieceType) {
            return true;
        }

        return false;
    }
}
