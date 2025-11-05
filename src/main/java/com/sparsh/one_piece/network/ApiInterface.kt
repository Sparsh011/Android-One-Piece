package com.sparsh.one_piece.network

import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.HeaderMap
import retrofit2.http.POST
import retrofit2.http.QueryMap
import retrofit2.http.Url

interface ApiInterface {
    @GET
    suspend fun <T> get(
        @Url url: String,
        @QueryMap queryParams: Map<String, Any> = mapOf(),
        @HeaderMap headers: Map<String, Any> = mapOf()
    ): Response<T>

    @POST
    suspend fun <T> post(
        @Url url: String,
        @Body body: Map<String, Any> = mapOf(),
        @HeaderMap headers: Map<String, Any> = mapOf()
    ): Response<T>
}