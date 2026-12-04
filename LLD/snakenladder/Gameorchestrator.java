import java.util.ArrayDeque;
import java.util.Deque;

public class Gameorchestrator {
    public Board board;
    public Deque<Player> players;
    private Dice dice;

    public void initializeGame(int boardSize,int numberOfPlayers,int diceCount){
        board=new Board(boardSize);

        players=new ArrayDeque<>();
        for(int i=numberOfPlayers-1;i>-1;i--){
            Player player=new Player();
            player.name="P"+(i+1);
            player.currentPosition=0;
            players.add(player);
        }

        dice=new Dice(diceCount);
    }

    public void startGame(){
        boolean isGameCompleted=false;
        while(!isGameCompleted){
            Player currentPlayer=players.poll();
            IO.println("Player "+ currentPlayer.name+" is playing");
            
            int diceValue=dice.rollDice();
            IO.println("Player "+ currentPlayer.name+" rolled got "+ diceValue);
            
            int newPosition=nextPosition(currentPlayer, currentPlayer.currentPosition+diceValue);
            
            if(newPosition>board.n*board.n-1){
                IO.println("Invalid position for player "+ currentPlayer.name);
                continue;
            }
            
            IO.println("Player "+ currentPlayer.name+" moved from "+ currentPlayer.currentPosition+" to "+ newPosition);
            currentPlayer.currentPosition=newPosition;
            
            if(newPosition==board.n*board.n-1){
                IO.println(currentPlayer.name+" has won the game");
                isGameCompleted=true;
                break;
            }
            IO.println("-----------------------------------------");
            players.add(currentPlayer);
        }
    }

    private int nextPosition(Player player, int position){
        if(position>board.n*board.n-1){
            IO.println("Invalid position for player "+ player.name);
            return player.currentPosition;
        }
        int[] cellNumber=board.getCellNumber(position);
        Jump jump=board.cells[cellNumber[0]][cellNumber[1]].jump;
        if(jump==null){
            return position;
        }
        if(jump.startPosition==position && jump.endPosition<board.n*board.n){
            return jump.endPosition;
        }
        return player.currentPosition;
    }
}
