package com.kmp.newsapp.util

import com.kmp.newsapp.exception.AppError

sealed class Resource<T>(
    val status: Status,
    val data: T? = null,
    val appError: AppError? = null
) {

    companion object {
        fun <T> success(data: T? = null): Resource<T> {
            return Success(data)
        }

        fun <T> error(data: T? = null, error: AppError? = null): Resource<T> {
            return Error(data, error)
        }

        fun <T> loading(data: T? = null): Resource<T> {
            return Loading(data)
        }

        fun <T> reloading(data: T? = null): Resource<T> {
            return Reloading(data)
        }

        fun <T> none(): Resource<T> {
            return None()
        }
    }

    class Success<T>(data: T?) : Resource<T>(Status.SUCCESS, data)
    class Error<T>(data: T?, appError: AppError?) :
        Resource<T>(Status.ERROR, data, appError)

    class Loading<T>(data: T?) : Resource<T>(Status.LOADING, data)
    class Reloading<T>(data: T?) : Resource<T>(Status.RELOADING, data)
    class None<T> : Resource<T>(Status.NONE)
}