package com.hani.postest7

import retrofit2.Call
import retrofit2.http.GET

interface Apiservice {

    @GET("en/books")
    fun getBooks(): Call<List<Book>>

}