public class King extends Pieces{

    public King(PieceColor color, Position position) {
        super(color, position);
    }

    @Override
    public boolean isValidMove(Position newPosition, Pieces[][] board) {
        int rowDiff = Math.abs(newPosition.getRow() - position.getRow());
        int colDiff = Math.abs(newPosition.getColumn() - position.getColumn());

        boolean oneMoveDiff = rowDiff <= 1 && colDiff <=1 && !(rowDiff == 0 && colDiff == 0);

        if(!oneMoveDiff) return false;

        Pieces targetPiece = board[newPosition.getRow()][newPosition.getColumn()];
        if(targetPiece == null) return true;
        else return targetPiece.color != this.color;
    }
}
