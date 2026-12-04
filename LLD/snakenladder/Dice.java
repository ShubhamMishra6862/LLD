
import java.util.concurrent.ThreadLocalRandom;

public class Dice {
    public int diceCount;
    public Dice(int diceCount){
        this.diceCount=diceCount;
    }

    public int rollDice(){
        int total=0;
        for(int i=0;i<diceCount;i++){
            total+=ThreadLocalRandom.current().nextInt(1,7);
        }
        return total;
    }
}
