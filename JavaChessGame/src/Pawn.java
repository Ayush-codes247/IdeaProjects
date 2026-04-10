
public class Pawn extends Pieces {

    public Pawn(PieceColor color, Position position) {
        super(color, position);
    }

    @Override
    public boolean isValidMove(Position newPosition, Pieces[][] board) {
        int forward = color == PieceColor.WHITE?-1 : 1;
        int rowDiff = (newPosition.getRow() - position.getRow())* forward;
        int colDiff = (newPosition.getColumn() - position.getColumn());

        //Forward move
        if(colDiff == 0 && rowDiff == 1 && board[newPosition.getRow()][newPosition.getRow()] == null){
            return true;
        }

        //initial two square move
        boolean isStartPosition = (color == PieceColor.WHITE && position.getRow() == 6 || color == PieceColor.BLACK && position.getRow() == 1);
        if (colDiff == 0 && rowDiff == 2 && isStartPosition && board[newPosition.getRow()][newPosition.getColumn()] == null) {
            int inBetween = position.getRow() + forward;
            if (board[inBetween][position.getColumn()] == null) {
                return true;
            }
        }

        //Captures
        if(Math.abs(colDiff) == 1 && Math.abs(rowDiff) == 1 && board[newPosition.getRow()][newPosition.getColumn()] != null && board[newPosition.getRow()][newPosition.getColumn()].color != this.color){
            return true;
        }

        return false;
    }
}
