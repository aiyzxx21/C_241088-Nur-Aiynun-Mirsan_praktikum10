
package com.veltix.praktikum10

import android.content.Context
import android.util.Log
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

object ApiClient {

    private const val BASE_URL = "https://api.risethub.web.id/v1/"

    lateinit var filmApi: FilmApi
        private set

    fun init(context: Context) {

        val sessionManager = SessionManager(context)

        val logging = HttpLoggingInterceptor { message ->
            Log.i("OkHttp", message)
        }.apply {
            level = HttpLoggingInterceptor.Level.BASIC
        }

        val client = OkHttpClient.Builder()
            .addInterceptor { chain ->

                val token = sessionManager.token()

                val request = chain.request().newBuilder()

                if (!token.isNullOrBlank()) {
                    request.header(
                        "Authorization",
                        "Bearer $token"
                    )
                }

                chain.proceed(request.build())
            }
            .addInterceptor(logging)
            .build()

        val retrofit = Retrofit.Builder()
            .baseUrl(BASE_URL)
            .client(client)
            .addConverterFactory(GsonConverterFactory.create())
            .build()

        filmApi = retrofit.create(FilmApi::class.java)
    }
}
