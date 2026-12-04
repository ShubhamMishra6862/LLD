public class Players {
    private String name;
    private Piece piece;

    public Players(String name, Piece piece) {
        this.name = name;
        this.piece = piece;
    }
    
    public String getName() {
        return name;
    }
    
    public Piece getPiece() {
        return piece;
    }
}
