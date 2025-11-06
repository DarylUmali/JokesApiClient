package ph.edu.comteq.jokesapiclient

import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import retrofit2.create

object RetrofitInstance {
    //base url
    private const val BASE_URL = "https://programmingwizards.tech/"
    private val loggingInterceptor = HttpLoggingInterceptor().apply {
           level = HttpLoggingInterceptor.Level.BODY
}

private val client = OkHttpClient.Builder()
    .addInterceptor{loggingInterceptor}.build()

private val retrofit = Retrofit.Builder()
    .baseUrl(BASE_URL).client(client)
    .addConverterFactory(GsonConverterFactory.create())
    .build()

val jokesAPI: JokesApiService = retrofit.create(JokesApiService::class.java)
}