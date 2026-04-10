public class Knight extends Pieces{
    public Knight(PieceColor color, Position position) {
        super(color, position);
    }

    @Override
    public boolean isValidMove(Position newPosition, Pieces[][] board) {
        if(newPosition.equals(this.position)){
            return false; //cant move to the same pos
        }
        int rowDiff = Math.abs(newPosition.getRow() - position.getRow());
        int colDiff = Math.abs(newPosition.getColumn()) - position.getColumn();

        boolean isValidMove = ((rowDiff == 2) && (colDiff == 1)) || ((rowDiff == 1) && (colDiff == 2));
        if(!isValidMove) return false;

        // Valid if new position is empty or opponent color piece there.

        Pieces targetPiece = board[newPosition.getRow()][newPosition.getColumn()];
        if(targetPiece == null){
            return true;
        }
        else return targetPiece.getColor() != this.color;
    }
}
