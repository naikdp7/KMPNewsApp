package usecase.base

abstract class BaseUseCaseParam(val reloading: Boolean=false) {
    abstract fun verify():Boolean
}