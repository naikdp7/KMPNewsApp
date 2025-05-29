package network

import exception.AppErrorCode
import exception.BaseError

class NetworkError(
    override val message: String = "",
    private val appErrorCode: AppErrorCode,
    private val throwable: Throwable? = null
) :
    BaseError()