
import java.util.concurrent.ThreadLocalRandom;

public class Board {
    public int n;
    Cell[][] cells;

    public Board(int n){
       
        this.n=n;
        cells=new Cell[n][n];
        for(int i=0;i<n;i++){
            for(int j=0;j<n;j++){
                cells[i][j]=new Cell();
            }
        }
         
        int numberOfSnakes=3;
        int numberOfLadders=3;
        addSnakesnLadders(numberOfSnakes, numberOfLadders);
        IO.println("Board created with "+numberOfSnakes+" snakes and "+numberOfLadders+" ladders");
    }

    private void addSnakesnLadders(int numberOfSnakes,int numberOfLadders){
        while(numberOfSnakes>0){
            int snakeHead=ThreadLocalRandom.current().nextInt(1,n*n-1);
            int snakeTail=ThreadLocalRandom.current().nextInt(1,snakeHead);

            int[] headCell=getCellNumber(snakeHead);
            
            Jump snake=new Jump(snakeHead,snakeTail);
            cells[headCell[0]][headCell[1]].jump=snake;
            IO.println("Snake added from " + snakeHead + " to " + snakeTail);
            numberOfSnakes--;
        }

        while(numberOfLadders>0){
            int ladderBottom=ThreadLocalRandom.current().nextInt(1,n*n-1);
            int ladderTop=ThreadLocalRandom.current().nextInt(ladderBottom,n*n);

            int[] bottomCell=getCellNumber(ladderBottom);
            
            Jump ladder=new Jump(ladderBottom,ladderTop);
            cells[bottomCell[0]][bottomCell[1]].jump=ladder;
            IO.println("Ladder added from " + ladderBottom + " to " + ladderTop);   
            numberOfLadders--;
        }
    }

    public int[] getCellNumber(int position){
        int row=position/n;
        int col=position%n;
        return new int[]{row,col};
    }

}
