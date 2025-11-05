package com.sparsh.one_piece.ui.morgans

import com.sparsh.one_piece.util.OPError


data class UiState<T>(
    val data: T? = null,
    val isLoading: Boolean = false,
    val isIdle: Boolean = false,
    val error: OPError? = null
)