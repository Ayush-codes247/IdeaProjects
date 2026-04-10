public class Bishop extends Pieces{
    public Bishop(PieceColor color, Position position) {
        super(color, position);
    }

    @Override
    public boolean isValidMove(Position newPosition, Pieces[][] board) {
        int rowDiff = Math.abs(newPosition.getRow() - position.getRow());
        int colDiff = Math.abs(newPosition.getColumn() - position.getColumn());

        if(rowDiff != colDiff) return false;

        int rowStep = newPosition.getRow() > position.getRow() ? 1 : -1;
        int colStep = newPosition.getColumn() > position.getColumn() ? 1 : -1;

        int steps = rowDiff - 1;

        for(int i = 1; i <= steps; i++){
            if(board[position.getRow() + i*rowStep][position.getColumn() + i*colStep] != null) return false;
        }

        Pieces targetPiece = board[newPosition.getRow()][newPosition.getColumn()];

        if(targetPiece == null) return true;
        else if(targetPiece.getColor() != this.color) return true;
        else return false;
    }
}
