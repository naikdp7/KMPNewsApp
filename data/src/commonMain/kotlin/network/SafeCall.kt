package network

import exception.AppErrorCode
import io.ktor.client.call.NoTransformationFoundException
import io.ktor.client.call.body
import io.ktor.client.network.sockets.SocketTimeoutException
import io.ktor.client.statement.HttpResponse
import io.ktor.util.network.UnresolvedAddressException


suspend inline fun <reified T> safeCall(
    execute: () -> HttpResponse
): T {
    val response = try {
        execute()
    } catch (e: SocketTimeoutException) {
        throw NetworkError(
            message = "Request timeout",
            appErrorCode = AppErrorCode.RequestTimeOutError,
            throwable = e
        )
    } catch (e: UnresolvedAddressException) {
        throw NetworkError(
            message = "No Internet Connection",
            appErrorCode = AppErrorCode.NoInternetError,
            throwable = e
        )
    } catch (e: Exception) {
        throw NetworkError(
            message = "Something went wrong",
            appErrorCode = AppErrorCode.SomethingWentWrongError,
            throwable = e
        )
    }

    return responseToResult(response)
}

suspend inline fun <reified T> responseToResult(
    response: HttpResponse
): T {
    return when (response.status.value) {
        in 200..299 -> {
            try {
                response.body<T>()
            } catch (e: NoTransformationFoundException) {
                throw NetworkError(
                    message = "Serialization error",
                    appErrorCode = AppErrorCode.SerializationError,
                    throwable = e
                )
            }
        }

        408 -> throw NetworkError(
            message = "Request timeout",
            appErrorCode = AppErrorCode.RequestTimeOutError
        )

        429 -> throw NetworkError(
            message = "Too many requests",
            appErrorCode = AppErrorCode.TooManyRequestsError
        )

        in 500..599 -> throw NetworkError(
            message = "Server error",
            appErrorCode = AppErrorCode.ServerError
        )

        else -> throw NetworkError(
            message = "Unknown error",
            appErrorCode = AppErrorCode.UnknownError
        )
    }
}