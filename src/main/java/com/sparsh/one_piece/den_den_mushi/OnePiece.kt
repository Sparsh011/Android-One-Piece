package com.sparsh.one_piece.den_den_mushi

object OnePiece {
    internal lateinit var grandLine: GrandLine
        private set

    fun start(grandLine: GrandLine) {
        this.grandLine = grandLine
    }
}