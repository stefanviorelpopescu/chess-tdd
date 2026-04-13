package org.digitalstack.chess;

public class ChessBoard {

    public static int BOARD_WIDTH = 7;
    public static int BOARD_HEIGHT = 7;

    private final Pawn[][] pieces;

    public ChessBoard() {
        pieces = new Pawn[BOARD_WIDTH][BOARD_HEIGHT];
    }

    public void add(Pawn pawn, int xCoordinate, int yCoordinate, PieceColor pieceColor)
    {
        //daca poz e valida
        if(!isLegalBoardPosition(xCoordinate, yCoordinate))
        {
            pawn.setXCoordinate(-1);
            pawn.setYCoordinate(-1);
            return;
        }

        //daca poz e ocuapta
        if(pieces[xCoordinate][yCoordinate] != null)
        {
            pawn.setXCoordinate(-1);
            pawn.setYCoordinate(-1);
            return;
        }

        pieces[xCoordinate][yCoordinate] = pawn;
        pawn.setChessBoard(this);
        pawn.setXCoordinate(xCoordinate);
        pawn.setYCoordinate(yCoordinate);
    }

    public boolean isLegalBoardPosition(int xCoordinate, int yCoordinate)
    {
        return xCoordinate >= 0 && xCoordinate < BOARD_WIDTH && yCoordinate >= 0 && yCoordinate < BOARD_HEIGHT;
    }
}
