package com.ashutosh.cleanarchitecture.data.api

import com.ashutosh.cleanarchitecture.constant.ConstantData.BASE_URL
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

object RetrofitInstance {
    private const val APP_BASE_URL = BASE_URL ;
    val api : NewsApi by lazy {
        Retrofit.Builder().baseUrl(APP_BASE_URL)
            .addConverterFactory(GsonConverterFactory.create())
            .build().create(NewsApi::class.java)
    }
}