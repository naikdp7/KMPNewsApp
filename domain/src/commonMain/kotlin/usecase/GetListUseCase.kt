package com.kmp.newsapp.domain.usecase

import repository.UserRepository

open class GetListUseCase(val userRepository: UserRepository) {
    open fun execute(): String {
        return userRepository.login()
    }
}