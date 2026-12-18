package com.example.shoppingcartexcersise.model

import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

object RetroFitClient {
    private val retrofit = Retrofit.Builder()
        .baseUrl("https://fakestoreapi.com/")
        .addConverterFactory(
            GsonConverterFactory.create()
        )
        .build()

    val api: ProductApi =
        retrofit.create(ProductApi::class.java)
}