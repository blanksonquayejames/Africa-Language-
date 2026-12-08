package com.example.data.remote

import com.squareup.moshi.JsonClass
import okhttp3.OkHttpClient
import retrofit2.Response
import retrofit2.Retrofit
import retrofit2.converter.moshi.MoshiConverterFactory
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.POST
import java.util.concurrent.TimeUnit

@JsonClass(generateAdapter = true)
data class SyncProgressPayload(
    val lessonId: String,
    val languageId: String,
    val xpEarned: Int,
    val accuracyPercent: Int,
    val completedAtMillis: Long
)

@JsonClass(generateAdapter = true)
data class SyncBatchRequest(
    val events: List<SyncProgressPayload>
)

@JsonClass(generateAdapter = true)
data class SyncBatchResponse(
    val status: String,
    val syncedCount: Int,
    val message: String? = null
)

@JsonClass(generateAdapter = true)
data class HealthCheckResponse(
    val status: String,
    val countriesCount: Int? = null
)

/**
 * Retrofit contract matching the procedural PHP + MySQL/MariaDB backend endpoints
 * (/api/health.php, /api/sync_progress.php).
 */
interface PhpBackendApi {
    @GET("api/health.php")
    suspend fun checkHealth(): Response<HealthCheckResponse>

    @POST("api/sync_progress.php")
    suspend fun syncProgress(@Body request: SyncBatchRequest): Response<SyncBatchResponse>

    companion object {
        fun create(baseUrl: String): PhpBackendApi? {
            val normalized = baseUrl.trim().let {
                if (it.isEmpty()) return null
                if (it.endsWith("/")) it else "$it/"
            }
            if (!normalized.startsWith("http://") && !normalized.startsWith("https://")) {
                return null
            }
            val client = OkHttpClient.Builder()
                .connectTimeout(5, TimeUnit.SECONDS)
                .readTimeout(8, TimeUnit.SECONDS)
                .build()
            return Retrofit.Builder()
                .baseUrl(normalized)
                .client(client)
                .addConverterFactory(MoshiConverterFactory.create())
                .build()
                .create(PhpBackendApi::class.java)
        }
    }
}
