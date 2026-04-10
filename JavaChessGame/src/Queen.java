public class Queen extends Pieces {

    public Queen(PieceColor color, Position position) {
        super(color, position);
    }

    @Override
    public boolean isValidMove(Position newPosition, Pieces[][] board) {
        //for Horizontal , Vertical movement just rook type movements.
        if(newPosition.equals(this.position)) return false;

        int rowDiff = Math.abs(newPosition.getRow() - position.getRow());
        int colDiff = Math.abs(newPosition.getColumn() - position.getRow());

        //Straight move
        boolean straightLine = (newPosition.getRow() == position.getRow()) || (newPosition.getColumn() == position.getColumn());
        //Diagonal move
        boolean diagonal = rowDiff == colDiff;

        if(!straightLine && !diagonal) return false;

        int rowDirection = Integer.compare(newPosition.getRow(), this.position.getRow()); // Returns 1, 0 , -1
        int colDirection = Integer.compare(newPosition.getColumn(), this.position.getRow());

        int nextRow = this.position.getRow() + rowDirection;
        int nextCol = this.position.getColumn() + colDirection;
        while(nextRow != newPosition.getRow() || nextCol != newPosition.getColumn()) {
            if (board[nextRow][nextCol] != null) {
                return false;
            }
            nextRow += rowDirection;
            nextCol += colDirection;
        }
        Pieces targetPiece = board[newPosition.getRow()][newPosition.getColumn()];
        if(targetPiece == null) return true;
        else if(targetPiece.getColor() != this.color) return true;
        else return false;
    }
}
