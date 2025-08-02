package com.example.bugit.common

import com.example.bugit.bug_creation.data.remote.BugModelClass
import com.example.bugit.home.data.remote.BugsListModelClass
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.Headers
import retrofit2.http.POST


interface ServiceAPI {

    @Headers("Content-Type: application/json")
    @POST(Constants.END_POINT)
    suspend fun bugCreation(@Body bugModelClass: BugModelClass) : Response<Unit>

    @GET(Constants.END_POINT)
    suspend fun retrieveAllBugs() : List<BugsListModelClass>
}