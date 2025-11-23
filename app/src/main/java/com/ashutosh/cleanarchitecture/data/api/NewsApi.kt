package com.ashutosh.cleanarchitecture.data.api

import com.ashutosh.cleanarchitecture.data.model.NewResponseData
import com.ashutosh.cleanarchitecture.constant.ConstantData
import retrofit2.http.GET
import retrofit2.http.Query

interface NewsApi {

    @GET("everything")
    suspend fun getNews(
        @Query("q") query: String = "tesla",
        @Query("from") from: String = "2025-10-22",
        @Query("sortBy") sortBy: String = "publishedAt",
        @Query("apiKey") apiKey: String = ConstantData.API_KEY
    ): NewResponseData
}
