public class ChessBoard {
    private Pieces[][] board;

    public ChessBoard(){
        this.board = new Pieces[8][8];
    }

    private void setupPieces(){
        //Place rooks
        board[0][0] = new Rook(PieceColor.BLACK , new Position(0,0));
        board[7][7] = new Rook(PieceColor.WHITE, new Position(7,7));
        board[0][7] = new Rook(PieceColor.BLACK, new Position(0,7));
        board[7][0] = new Rook(PieceColor.WHITE, new Position(7,0));

        //Place knights
        board[0][1] = new Knight(PieceColor.BLACK, new Position(0,1));
        board[7][1] = new Knight(PieceColor.WHITE, new Position(7,1));
        board[0][6] = new Knight(PieceColor.BLACK, new Position(0,6));
        board[7][6] = new Knight(PieceColor.WHITE, new Position(7,6));

        //Place bishops
        board[0][2] = new Bishop(PieceColor.BLACK, new Position(0,2));
        board[7][2] = new Bishop(PieceColor.WHITE, new Position(7,2));
        board[0][5] = new Bishop(PieceColor.BLACK, new Position(0,5));
        board[7][5] = new Bishop(PieceColor.WHITE, new Position(7,5));

        //Place queen
        board[0][3] = new Queen(PieceColor.BLACK, new Position(0,3));
        board[7][3] = new Queen(PieceColor.WHITE, new Position(7,3));

        //Place king
        board[0][4] = new King(PieceColor.BLACK, new Position(0,4));
        board[7][4] = new King(PieceColor.WHITE, new Position(7,4));

        //Place pawns
        for(int i = 0; i < 8 ; i++){
            board[1][i] = new Pawn(PieceColor.BLACK, new Position(1,i));
            board[6][i] = new Pawn(PieceColor.WHITE, new Position(6,i));
        }
    }

    public void movePiece(Position start, Position end){
        if(board[start.getRow()][start.getColumn()] != null && board[start.getRow()][start.getColumn()].isValidMove(end, board)){
            //Perform the move
            board[end.getRow()][end.getColumn()] = board[start.getRow()][start.getColumn()];
            //Update the board
            board[end.getRow()][end.getColumn()].setPosition(end);
            //Clear the start pos
            board[start.getRow()][start.getColumn()] = null;

        }
    }
}
