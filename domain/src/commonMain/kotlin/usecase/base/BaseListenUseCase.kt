package usecase.base

abstract class BaseListenUseCase<P:BaseUseCaseParam,R> {
    abstract fun execute(param: P):R
}