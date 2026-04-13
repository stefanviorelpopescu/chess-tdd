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

        int currentX = this.xCoordinate;
        int currentY = this.yCoordinate;

        int direction;

        // Decidem directia pawn-ului pe baza culorii
        // Daca pawn-ul e alb atunci de jos merge in sus pe tabla
        // Daca pawn-ul e negru, atunci de sus merge in jos pe tabla
        if (pieceColor == PieceColor.WHITE) {
            direction = 1;
        } else {
            direction = -1;
        }

        // Decidem tipul miscarii pe tabla
        if (movementType == MovementType.MOVE) {
            if (newX == currentX  && newY == currentY + direction) {
                this.xCoordinate = newX;
                this.yCoordinate = newY;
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
