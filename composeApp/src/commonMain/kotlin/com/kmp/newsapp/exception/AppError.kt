package com.kmp.newsapp.exception

import exception.AppErrorCode
import exception.BaseError

class AppError(override val message:String,val appErrorCode: AppErrorCode): BaseError() {

}