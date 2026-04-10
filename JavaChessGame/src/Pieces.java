public abstract class Pieces {
    protected PieceColor color;
    protected Position position;


    public Pieces(PieceColor color, Position position) {
        this.position = position;
        this.color = color;
    }

    public PieceColor getColor() {
        return color;
    }

    public Position getPosition(){
        return position;
    }

    public void setPosition(Position position){
        this.position = position;
    }

    public abstract boolean isValidMove(Position newPosition , Pieces[][] board);

}
