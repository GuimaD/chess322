package org.game;

import java.util.Collection;

public abstract class Piece {

    private PieceType pieceType;
    private Alliance pieceAlliance;
    private int piecePosition;
    private boolean isFirstMove;
    private int cachedHashCode;

    enum PieceType {
        PAWN(100, "P"),
        KNIGHT(300, "N"),
        BISHOP(330, "B"),
        ROOK(500, "R"),
        QUEEN(900, "Q"),
        KING(1000, "K");

        private int pointValue;
        private String letterIdentifier;

        PieceType(int pointValue, String letterIdentifier) {
            this.pointValue = pointValue;
            this.letterIdentifier = letterIdentifier;
        }

        public int getPointValue() {
            return pointValue;
        }

        public String getLetterIdentifier() {
            return letterIdentifier;
        }
    }

    Piece(PieceType pieceType, Alliance pieceAlliance, int piecePosition, boolean isFirstMove) {
        this.pieceType = pieceType;
        this.pieceAlliance = pieceAlliance;
        this.piecePosition = piecePosition;
        this.isFirstMove = isFirstMove;
    }

    public PieceType getPieceType() {
        return pieceType;
    }

    public Alliance getPieceAlliance() {
        return pieceAlliance;
    }

    public int getPiecePosition() {
        return piecePosition;
    }

    public boolean isFirstMove() {
        return isFirstMove;
    }

    public int getPieceValue() {
        return pieceType.getPointValue();
    }

    public int locationBonus() {

    }

    public abstract Piece getMovedPiece(Move move);

    public abstract Collection<Move> calculateLegalMoves(Board board);

    public abstract boolean equals(Object other);

    public abstract int hashCode();

}
