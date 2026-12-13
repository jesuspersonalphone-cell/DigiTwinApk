package com.aplusglobal.digitwin.net

import com.aplusglobal.digitwin.BuildConfig
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import okhttp3.MediaType.Companion.toMediaType
import okhttp3.OkHttpClient
import okhttp3.Request
import okhttp3.RequestBody.Companion.toRequestBody
import org.json.JSONObject
import java.util.concurrent.TimeUnit

data class ChatResult(
    val reply: String,
    val taskId: String?,
    val taskStatus: String?,
)

/** Session token holder; populate after user authentication in production. */
object SessionStore {
    @Volatile
    var bearerToken: String? = null
}

object ManusClient {
    private val http = OkHttpClient.Builder()
        .connectTimeout(15, TimeUnit.SECONDS)
        .readTimeout(30, TimeUnit.SECONDS)
        .build()

    suspend fun sendMessage(userId: String, text: String): ChatResult = withContext(Dispatchers.IO) {
        val body = JSONObject()
            .put("user_id", userId)
            .put("text", text)
            .put("channel", "android")
            .toString()
            .toRequestBody("application/json".toMediaType())

        val reqBuilder = Request.Builder()
            .url("${BuildConfig.WORKER_BASE_URL}/v1/chat")
            .post(body)

        SessionStore.bearerToken?.takeIf { it.isNotBlank() }?.let { token ->
            reqBuilder.addHeader("Authorization", "Bearer $token")
        }

        http.newCall(reqBuilder.build()).execute().use { response ->
            val raw = response.body?.string().orEmpty()
            if (!response.isSuccessful) error("Worker error ${response.code}: $raw")
            val json = JSONObject(raw)
            ChatResult(
                reply = json.optString("reply", "(no reply)"),
                taskId = json.optString("task_id").takeIf { it.isNotEmpty() && it != "null" },
                taskStatus = json.optString("task_status").takeIf { it.isNotEmpty() && it != "null" },
            )
        }
    }
}
