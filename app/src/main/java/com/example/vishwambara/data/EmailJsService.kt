package com.example.vishwambara.data

import android.util.Log
import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.engine.cio.CIO
import io.ktor.client.plugins.contentnegotiation.ContentNegotiation
import io.ktor.client.request.post
import io.ktor.client.request.setBody
import io.ktor.http.ContentType
import io.ktor.http.contentType
import io.ktor.serialization.kotlinx.json.json
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.Json

@Serializable
data class EmailJsRequest(
    val service_id: String,
    val template_id: String,
    val user_id: String,
    val template_params: TemplateParams
)

@Serializable
data class TemplateParams(
    val user_email: String,
    val otp: String
)

sealed class EmailResult {
    object Success : EmailResult()
    data class Error(val message: String) : EmailResult()
}

class EmailJsService {
    private val client = HttpClient(CIO) {
        install(ContentNegotiation) {
            json(Json {
                prettyPrint = true
                isLenient = true
                ignoreUnknownKeys = true
            })
        }
    }

    private val serviceId = "service_qxf26bd"
    private val templateId = "template_1fbn2bp"
    private val userId = "X-XsTM1Ty5Ty9yLs7"

    private fun logRequest(templateParams: TemplateParams) {
        Log.d("[EmailJS]", "service_id: $serviceId")
        Log.d("[EmailJS]", "template_id: $templateId")
        Log.d("[EmailJS]", "user_id: $userId")
        Log.d("[EmailJS]", "template_params: $templateParams")
    }

    suspend fun sendEmail(toEmail: String, otp: String): EmailResult {
        val templateParams = TemplateParams(user_email = toEmail, otp = otp)
        logRequest(templateParams)

        return try {
            val response = client.post("https://api.emailjs.com/api/v1.0/email/send") {
                contentType(ContentType.Application.Json)
                setBody(
                    EmailJsRequest(
                        service_id = serviceId,
                        template_id = templateId,
                        user_id = userId,
                        template_params = templateParams
                    )
                )
            }

            if (response.status.value == 200) {
                Log.d("[EmailJS]", "Status: SUCCESS")
                EmailResult.Success
            } else {
                val errorBody = response.body<String>()
                Log.d("[EmailJS]", "Status: FAILED")
                Log.e("[EmailJS]", "Error: $errorBody")
                EmailResult.Error("Failed with status: ${response.status.value}. Body: $errorBody")
            }
        } catch (e: Exception) {
            Log.d("[EmailJS]", "Status: FAILED")
            Log.e("[EmailJS]", "Error (Exception): ${e.message}")
            EmailResult.Error("Exception: ${e.message}")
        }
    }
}