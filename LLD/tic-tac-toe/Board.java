public class Board {
    Piece[][] board;

    public Board(int size){
        board =new Piece[size][size];
    }

    Piece[][] getBoard(){
        return board;
    }

    boolean addPiece(Piece piece, int x, int y){
        if(board[x][y] == null){
            board[x][y] = piece;
            return true;
        }
        return false;
    }

    void printBoard(){
        for(int i=0;i<board.length;i++){
            for(int j=0;j<board[i].length;j++){
                if(board[i][j]==null){
                    System.out.print(" | - | ");
                }else{
                    System.out.print(" | " + board[i][j].getPieceType() + " | ");
                }
            }
            System.out.println();
        }
    }

    boolean isFull(){
        for(int i=0;i<board.length;i++){
            for(int j=0;j<board[i].length;j++){
                if(board[i][j]==null){
                    return false;
                }
            }
        }
        return true;
    }
}
