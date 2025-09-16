package com.example.myfinalassignment.network

import com.example.myfinalassignment.model.LoginResponse
import com.example.myfinalassignment.model.DashboardResponse
import retrofit2.Call
import retrofit2.http.*

interface ApiService {

    // LOGIN endpoint
    @FormUrlEncoded
    @POST("login")  // <-- match your Postman JSON login endpoint
    fun login(
        @Field("username") username: String,
        @Field("password") password: String
    ): Call<LoginResponse>

    // DASHBOARD endpoint
    @GET("dashboard")  // <-- match your Postman JSON dashboard endpoint
    fun getDashboard(
        @Header("Authorization") keypass: String   // Example: "Bearer fitness"
    ): Call<List<DashboardResponse>>
}
