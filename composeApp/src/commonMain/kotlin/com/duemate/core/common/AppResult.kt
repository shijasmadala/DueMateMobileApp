package com.duemate.core.common

sealed interface AppResult<out T> {
    data class Success<T>(val data: T) : AppResult<T>

    data class Failure(val error: AppError) : AppResult<Nothing>
}

sealed interface AppError {
    val message: String

    data class Validation(override val message: String) : AppError

    data class Http(val code: Int, override val message: String) : AppError

    data class Network(override val message: String) : AppError

    data class Serialization(override val message: String) : AppError

    data class Unknown(override val message: String) : AppError
}
