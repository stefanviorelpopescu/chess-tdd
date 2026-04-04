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

    private void setPieceColor(PieceColor value) {
        pieceColor = value;
    }

    public void move(MovementType movementType, int newX, int newY) {
        // throw new UnsupportedOperationException("Need to implement Pawn.move()") ;

        /// if the new position are not within the grid, stop
        if(!chessBoard.isLegalBoardPosition(newX, newY)) {
            return;
        }
        /// a pawn can only move forward, meaning the x should remain the same
        if(xCoordinate != newX) {
            return;
        }
        /// actual movement
        if (movementType == MovementType.MOVE) {
            int nextY;

            if(pieceColor == PieceColor.BLACK) {
                nextY = yCoordinate--;
            } else {
                nextY = yCoordinate++;
            }
            if(newY != nextY) {
                return;
            }
            if(chessBoard != null){
                yCoordinate = newY;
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
