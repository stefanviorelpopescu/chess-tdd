package org.digitalstack.chess;

public class Pawn {

    private ChessBoard chessBoard;
    private int xCoordinate;
    private int yCoordinate;
    private PieceColor pieceColor;

    public Pawn(PieceColor pieceColor) {
        this.pieceColor = pieceColor;
    }

    public ChessBoard getChesssBoard() {
        return chessBoard;
    }

    public void setChessBoard(ChessBoard chessBoard) {
        this.chessBoard = chessBoard;
    }

    public int getXCoordinate() {
        return xCoordinate;
    }

    public void setXCoordinate(int value) {
        this.xCoordinate = value;
    }

    public int getYCoordinate() {
        return yCoordinate;
    }

    public void setYCoordinate(int value) {
        this.yCoordinate = value;
    }

    public PieceColor getPieceColor() {
        return this.pieceColor;
    }

    public void setPieceColor(PieceColor value) {
        pieceColor = value;
    }

    public void move(MovementType movementType, int newX, int newY) {
        if(movementType == MovementType.MOVE){
            if(newX!=xCoordinate || newY!=yCoordinate+1 ||!chessBoard.isLegalBoardPosition(newX, newY)|| chessBoard.getPieces()[newX][newY]!=null)
                throw new UnsupportedOperationException("Invalid move") ;
            else
                chessBoard.add(this, newX, newY, this.pieceColor);
        }
        else if(movementType == MovementType.CAPTURE){
            if(newX < 0 || newX >= ChessBoard.BOARD_WIDTH || newY < 0 || newY >=ChessBoard.BOARD_HEIGHT )
                throw new UnsupportedOperationException("Invalid capture") ;
            else
                if(newY!=yCoordinate+1 || (newX!=xCoordinate-1 && newX!=xCoordinate+1))
                    throw new UnsupportedOperationException("Invalid capture");
                else
                    if(chessBoard.getPieces()[newX][newY] == null)
                        throw new UnsupportedOperationException("Invalid capture");
                    else {
                        chessBoard.add(this, newX, newY, this.pieceColor);
                    }
        }

    }

    @Override
    public String toString() {
        return currentPositionAsString();
    }

    protected String currentPositionAsString() {
        return String.format("Current X: %s\nCurrent Y: %s\nPiece Color: %s", xCoordinate, yCoordinate, pieceColor);
    }
}
