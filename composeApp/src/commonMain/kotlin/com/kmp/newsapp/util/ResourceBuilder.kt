package com.kmp.newsapp.util

import androidx.compose.runtime.Composable
import androidx.compose.runtime.State
import exception.AppError

@Suppress("ktlint:standard:function-naming")
@Composable
fun <T> ResourceBuilder(
    resource: State<Resource<T>>,
    onLoading: @Composable () -> Unit = {},
    onNone: @Composable () -> Unit = {},
    onReloading: @Composable () -> Unit = {},
    onSuccess: @Composable (T) -> Unit = {},
    onError: @Composable (AppError) -> Unit = {},
) {
    when (resource.value) {
        is Resource.Loading -> {
            onLoading()
        }

        is Resource.Reloading -> {
            onReloading()
        }

        is Resource.Success -> {
            (resource.value as Resource.Success).data?.let { onSuccess(it) }
        }

        is Resource.Error -> {
            (resource.value as Resource.Error).appError?.let {
                onError(it)
            }
        }
        is Resource.None -> {
            onNone()
        }

        else -> {}
    }
}
