package exception

class AppError(
    override val message: String,
    val appErrorCode: AppErrorCode,
    val throwable: Throwable? = null
) : BaseError() {

}