package com.sparsh.one_piece.ui.morgans

sealed class UiResponseTypes {
    data class ApiCallResponse<T>(val data: T? = null) : UiResponseTypes()
}