package usecase.base

abstract class BaseUseCase<P:BaseUseCaseParam,R> {
    abstract suspend fun execute(param: P):R
}