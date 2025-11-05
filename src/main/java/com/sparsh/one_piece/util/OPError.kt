package com.sparsh.one_piece.util

data class OPError(
    val errorCode: Int,
    val errorMessage: String,
    val exception: Throwable? = null
)