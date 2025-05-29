package exception

sealed class AppErrorCode{
    //Network error
    data object RequestTimeOutError : AppErrorCode()
    data object NoInternetError : AppErrorCode()
    data object SomethingWentWrongError : AppErrorCode()
    data object SerializationError : AppErrorCode()
    data object TooManyRequestsError : AppErrorCode()
    data object ServerError : AppErrorCode()
    data object UnknownError : AppErrorCode()
    //Validation error
    data object InvalidParam : AppErrorCode()
}