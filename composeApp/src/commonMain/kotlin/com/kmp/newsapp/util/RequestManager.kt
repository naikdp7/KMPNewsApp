package com.kmp.newsapp.util

import exception.AppError
import exception.AppErrorCode
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.IO
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.SharedFlow
import kotlinx.coroutines.launch
import usecase.base.BaseUseCaseParam

class RequestManager<T>(
    private val params: BaseUseCaseParam, private val createCall: suspend () -> T
) {
    private val _resource = MutableSharedFlow<Resource<T>>()
    val resource: SharedFlow<Resource<T>> = _resource

    init {
        CoroutineScope(Dispatchers.IO).launch {
            if (params.reloading) {
//                _resource.emit(Resource.Reloading(null))
            } else {
                _resource.emit(Resource.Loading(null))
            }
            try {
                params.verify()
                val response = createCall()
                _resource.emit(Resource.success(data = response))
            } catch (e: Exception) {
                if (e is AppError) {
                    _resource.emit(Resource.error(data = null, error = e))
                } else {
                    _resource.emit(
                        Resource.error(
                            error = AppError(
                                message = "Something went wrong",
                                appErrorCode = AppErrorCode.SomethingWentWrongError,
                                throwable = e
                            )
                        )
                    )
                }
            }
        }
    }
}
