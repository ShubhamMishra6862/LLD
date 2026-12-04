public class Dice {
    publicint diceCount;
    public Dice(int diceCount){
        this.diceCount=diceCount;
    }

    public int rollDice(){
        int total=0;
        for(int i=0;i<diceCount;i++){
            total+=threadLocalRandom.current().nextInt(1,7);
        }
        return total;
    }
}
