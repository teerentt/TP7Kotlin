package com.isetr.tp5app.data.api

import okhttp3.OkHttpClient
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import java.util.concurrent.TimeUnit

object RetrofitInstance {
    //URL de base fournie par l'utilisateur
    private const val BASE_URL="https://gestionetudiantsnew-copy-production.up.railway.app/"
    val client= OkHttpClient.Builder()

    //augmente le delai d'attente pour la connexion, la lecture et l'ecriture des données
        .connectTimeout(30, TimeUnit.SECONDS)
        .readTimeout(60, TimeUnit.SECONDS)
        .writeTimeout(30, TimeUnit.SECONDS)
        .build()

    private val retrofit by lazy{
        Retrofit.Builder()
            .baseUrl(BASE_URL)
            .addConverterFactory(GsonConverterFactory.create())
            .client(client)
            .build()
    }
    val api:EtudiantApi by lazy{
        retrofit.create(EtudiantApi::class.java)
    }

}

