package com.sparsh.one_piece.network

data class RequestModel(
    val requestType: RequestType,
    val url: String,
    val body: Map<String, Any> = mapOf(),
    val queryParams: Map<String, Any> = mapOf(),
    val headers: Map<String, Any> = mapOf()
)

enum class RequestType {
    GET,
    POST,
}