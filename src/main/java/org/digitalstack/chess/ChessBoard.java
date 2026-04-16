package org.digitalstack.chess;

public class ChessBoard {

    public static int BOARD_WIDTH = 7;
    public static int BOARD_HEIGHT = 7;

    private final Pawn[][] pieces;

    public ChessBoard() {
        pieces = new Pawn[BOARD_WIDTH][BOARD_HEIGHT];
    }

    public Pawn getPiece(int xCoordinate, int yCoordinate){
        return pieces[xCoordinate][yCoordinate];
    }

    public void movePiece(Pawn pawn, int newX, int newY){
        pieces[pawn.getXCoordinate()][pawn.getYCoordinate()] = null;
        pawn.setXCoordinate(newX);
        pawn.setYCoordinate(newY);
        pieces[newX][newY] = pawn;
    }

    public void add(Pawn pawn, int xCoordinate, int yCoordinate, PieceColor pieceColor) {
        //throw new UnsupportedOperationException("Need to implement ChessBoard.add()");
        if(isLegalBoardPosition(xCoordinate,yCoordinate)){
            if(pieces[xCoordinate][yCoordinate] == null) {
                pawn.setChessBoard(this);
                pawn.setXCoordinate(xCoordinate);
                pawn.setYCoordinate(yCoordinate);
                pieces[xCoordinate][yCoordinate] = pawn;
            }else{
                pawn.setXCoordinate(-1);
                pawn.setYCoordinate(-1);
            }
        }else{
            pawn.setXCoordinate(-1);
            pawn.setYCoordinate(-1);
        }
    }

    public boolean isLegalBoardPosition(int xCoordinate, int yCoordinate) {
        //throw new UnsupportedOperationException("Need to implement ChessBoard.IsLegalBoardPosition()");
        if(xCoordinate >= 0 && xCoordinate < 7 && yCoordinate >= 0 && yCoordinate < 7)
            return true;
        else
            return false;
    }
}
