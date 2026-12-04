public class Board {
    public int n;
    Cell[][] cells;

    public Board(int n){
       
        this.n=n;
        cells=new Cell[n][n];
        for(int i=0;i<n;i++){
            for(int j=0;j<n;j++){
                cells[i][j]=new Cell(i,j);
            }
        }
         
        int numberOfSnakes=3;
        int numberOfLadders=3;
        addSnakesnLadders(numberOfSnakes, numberOfLadders);
    }

    private void addSnakesnLadders(int numberOfSnakes,int numberOfLadders){
        while(numberOfSnakes>0){
            int snakeHead=threadLocalRandom.current().nextInt(1,n*n-1);
            int snakeTail=threadLocalRandom.current().nextInt(1,snakeHead);

            int[] headCell=getCellNumber(snakeHead);
            
            Jump snake=new Jump(snakeHead,snakeTail);
            cells[headCell[0]][headCell[1]].jump=snake;

            numberOfSnakes--;
        }

        while(numberOfLadders>0){
            int ladderBottom=threadLocalRandom.current().nextInt(1,n*n-1);
            int ladderTop=threadLocalRandom.current().nextInt(ladderBottom,n*n);

            int[] bottomCell=getCellNumber(ladderBottom);
            
            Jump ladder=new Jump(ladderBottom,ladderTop);
            cells[bottomCell[0]][bottomCell[1]].jump=ladder;

            numberOfLadders--;
        }
    }

    public int[] getCellNumber(int position){
        int row=position/n;
        int col=position%n;
        return new int[]{row,col};
    }

}
