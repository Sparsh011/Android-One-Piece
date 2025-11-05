package com.sparsh.one_piece.util

import com.sparsh.one_piece.network.ApiResponse
import com.sparsh.one_piece.network.ApiService
import com.sparsh.one_piece.network.RequestModel
import com.sparsh.one_piece.network.RequestType
import retrofit2.Response
import java.net.SocketTimeoutException

class BaseRepository {
    suspend fun <T> makeApiRequest(requestModel: RequestModel): ApiResponse {
        return when (requestModel.requestType) {
            RequestType.GET -> get<T>(requestModel)
            RequestType.POST -> post<T>(requestModel)
        }
    }

    private suspend fun <T> get(requestModel: RequestModel): ApiResponse {
        return safeApiCall {
            ApiService.api.get<T>(
                url = requestModel.url,
                queryParams = requestModel.queryParams,
                headers = requestModel.headers
            )
        }
    }

    private suspend fun <T> post(requestModel: RequestModel): ApiResponse {
        return safeApiCall {
            ApiService.api.post<T>(
                url = requestModel.url,
                body = requestModel.body,
                headers = requestModel.headers
            )
        }
    }

    private suspend fun <T> safeApiCall(apiCall: suspend () -> Response<T>): ApiResponse {
        try {
            val response = apiCall()
            return if (response.isSuccessful) {
                ApiResponse.Success(response)
            } else {
                ApiResponse.Error(
                    error = OPError(
                        errorCode = response.code(),
                        errorMessage = response.errorBody()?.string() ?: "Something Went Wrong!"
                    )
                )
            }
        } catch (e: SocketTimeoutException) {
            return ApiResponse.Error(
                error = OPError(
                    errorCode = 1000,
                    errorMessage = "Request timeout",
                    exception = e
                )
            )
        } catch (e: Exception) {
            return ApiResponse.Error(
                error = OPError(
                    errorCode = 1001,
                    errorMessage = e.message ?: "Something Went Wrong!",
                    exception = e
                )
            )
        }
    }
}