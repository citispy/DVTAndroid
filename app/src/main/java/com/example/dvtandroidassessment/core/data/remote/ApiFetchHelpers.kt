package com.example.dvtandroidassessment.core.data.remote

import com.example.dvtandroidassessment.core.domain.DataError
import com.example.dvtandroidassessment.core.domain.Result
import kotlinx.coroutines.CancellationException
import retrofit2.Response
import java.net.SocketTimeoutException
import java.nio.channels.UnresolvedAddressException

suspend fun <T> safeApiCall(
    apiCall: suspend () -> Response<T>
): Result<T, DataError.Remote> {
    return try {
        apiCall().fetch()
    } catch (e: SocketTimeoutException) {
        Result.Error(DataError.Remote.REQUEST_TIMEOUT)
    } catch (e: UnresolvedAddressException) {
        Result.Error(DataError.Remote.NO_INTERNET)
    } catch (e: CancellationException) {
        throw e
    } catch (e: Exception) {
        Result.Error(DataError.Remote.UNKNOWN)
    }
}

/**
 * Fetch [T] from the API.
 *
 * If the server returns a `null` response body, an [Exception] will be thrown.
 */
private fun <T> Response<T>.fetch(): Result<T, DataError.Remote> {
    if (isSuccessful) {
        body()?.let { return Result.Success(it) }
    } else {
        return unsuccessfulResponseToResult(this)
    }

    return Result.Error(DataError.Remote.UNKNOWN)
}

/**
 * Helper for handling known API errors.
 */
private fun <T> unsuccessfulResponseToResult(response: Response<T>): Result<T, DataError.Remote> {
    return when (response.code()) {
        408 -> Result.Error(DataError.Remote.REQUEST_TIMEOUT)
        429 -> Result.Error(DataError.Remote.TOO_MANY_REQUESTS)
        in 500..599 -> Result.Error(DataError.Remote.SERVER)
        else -> Result.Error(DataError.Remote.UNKNOWN)
    }
}
