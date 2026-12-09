package com.example.admicam
import com.google.gson.GsonBuilder
import okhttp3.OkHttpClient
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import java.util.concurrent.TimeUnit
object RetrofitCliente {
    private const val URL_API = BuildConfig.URL_API
    private val clienteHttp: OkHttpClient = OkHttpClient.Builder()
        .connectTimeout(15, TimeUnit.SECONDS)
        .readTimeout(20, TimeUnit.SECONDS)
        .writeTimeout(20, TimeUnit.SECONDS)
        .build()
    private val gson = GsonBuilder().setLenient().create()
    val ruta: Funciones = Retrofit.Builder()
        .baseUrl(URL_API)
        .client(clienteHttp)
        .addConverterFactory(GsonConverterFactory.create(gson))
        .build()
        .create(Funciones::class.java)
}
