package com.duemate.core.network

import com.duemate.core.common.AppError
import com.duemate.core.common.AppResult
import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.plugins.ClientRequestException
import io.ktor.client.plugins.RedirectResponseException
import io.ktor.client.plugins.ResponseException
import io.ktor.client.plugins.ServerResponseException
import io.ktor.client.statement.HttpResponse
import io.ktor.client.statement.bodyAsText
import kotlin.coroutines.cancellation.CancellationException
import kotlinx.serialization.Serializable
import kotlinx.serialization.SerializationException
import kotlinx.serialization.json.Json
import kotlinx.serialization.json.JsonArray
import kotlinx.serialization.json.JsonElement
import kotlinx.serialization.json.JsonObject
import kotlinx.serialization.json.JsonPrimitive
import kotlinx.serialization.json.contentOrNull

suspend inline fun <reified T> HttpClient.safeApiCall(
    json: Json,
    crossinline request: suspend HttpClient.() -> HttpResponse,
): AppResult<T> {
    return try {
        val response = request()
        AppResult.Success(response.body())
    } catch (exception: CancellationException) {
        throw exception
    } catch (exception: ClientRequestException) {
        AppResult.Failure(
            AppError.Http(
                code = exception.response.status.value,
                message = exception.response.errorMessage(json),
            ),
        )
    } catch (exception: ServerResponseException) {
        AppResult.Failure(
            AppError.Http(
                code = exception.response.status.value,
                message = exception.response.errorMessage(json),
            ),
        )
    } catch (exception: RedirectResponseException) {
        AppResult.Failure(
            AppError.Http(
                code = exception.response.status.value,
                message = "Unexpected redirect from the server.",
            ),
        )
    } catch (exception: ResponseException) {
        AppResult.Failure(
            AppError.Http(
                code = exception.response.status.value,
                message = exception.message ?: "Request failed.",
            ),
        )
    } catch (exception: SerializationException) {
        AppResult.Failure(
            AppError.Serialization(
                exception.message ?: "Could not read the server response.",
            ),
        )
    } catch (exception: Exception) {
        val message = exception.message.orEmpty()
        if (message.contains("Unable to resolve host", ignoreCase = true) ||
            message.contains("Connection refused", ignoreCase = true) ||
            message.contains("Network", ignoreCase = true) ||
            message.contains("timed out", ignoreCase = true)
        ) {
            AppResult.Failure(
                AppError.Network("Unable to reach DueMate. Check your connection and try again."),
            )
        } else {
            AppResult.Failure(AppError.Unknown(message.ifBlank { "Something went wrong." }))
        }
    }
}

@Serializable
private data class ApiErrorBody(
    val detail: JsonElement? = null,
)

@PublishedApi
internal suspend fun HttpResponse.errorMessage(json: Json): String {
    val raw = runCatching { bodyAsText() }.getOrDefault("")
    if (raw.isBlank()) return "Request failed."

    val detail = runCatching { json.decodeFromString<ApiErrorBody>(raw).detail }.getOrNull()
        ?: return "Request failed."

    return when (detail) {
        is JsonPrimitive -> detail.contentOrNull ?: "Request failed."
        is JsonArray -> detail.mapNotNull { item ->
            (item as? JsonObject)?.get("msg")?.let { message ->
                (message as? JsonPrimitive)?.contentOrNull
            }
        }.joinToString(separator = "\n").ifBlank { "Request failed." }
        else -> "Request failed."
    }
}
