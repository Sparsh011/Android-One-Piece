package com.sparsh.one_piece.network

import com.sparsh.one_piece.util.OPError

sealed class ApiResponse {
    data class Success<T>(val data: T?) : ApiResponse()
    data class Error(val error: OPError?) : ApiResponse()
}