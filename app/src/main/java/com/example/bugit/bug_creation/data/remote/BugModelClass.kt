package com.example.bugit.bug_creation.data.remote

import com.google.gson.annotations.Expose
import com.google.gson.annotations.SerializedName

data class BugModelClass(
    @SerializedName("title")
    @Expose
    val title:String,
    @SerializedName("description")
    @Expose
    val description:String,
    @SerializedName("documents")
    @Expose
    val documents:List<String>,
    @SerializedName("date")
    @Expose
    val date:String
)
