public class Gameorchestrator {
    public Board board;
    public Deque<Player> players;
    private Dice dice;

    public void initializeGame(int boardSize,int numberOfPlayers,int diceCount){
        board=new Board(boardSize);
        players=new Deque<>();
        for(int i=0;i<numberOfPlayers;i++){
            Player player=new Player();
            player.name="P"+(i+1);
            player.position=0;
            players.add(player);
        }

        dice=new Dice(diceCount);
    }

    public void startGame(){
        boolean isGameCompleted=false;
        while(!isGameCompleted){
            Player currentPlayer=players.poll();
            players.offer(currentPlayer);
            
            int diceValue=dice.rollDice();
            int newPosition=nextPosition(currentPlayer.position+diceValue);
            
            if(newPosition>board.n*board.n){
                continue;
            }
            int[] cellNumber=board.getCellNumber(newPosition);
            Cell cell=board.cells[cellNumber[0]][cellNumber[1]];
            
            currentPlayer.position=newPosition;
            
            if(newPosition==board.n*board.n){
                System.out.println(currentPlayer.name+" has won the game");
                isGameCompleted=true;
                break;
            }
            players.add(currentPlayer);
        }
    }

    private int nextPosition(int position){
        int[] cellNumber=board.getCellNumber(position);
        Jump jump=board.cells[cellNumber[0]][cellNumber[1]].jump;
        
        if(jump==null){
            return position;
        }
        return jump.endPosition;
    }
}
