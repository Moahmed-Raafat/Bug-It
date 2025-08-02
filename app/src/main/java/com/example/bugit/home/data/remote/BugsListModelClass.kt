package com.example.bugit.home.data.remote

import com.example.bugit.bug_creation.data.remote.BugModelClass
import com.google.gson.annotations.Expose
import com.google.gson.annotations.SerializedName

data class BugsListModelClass(
    @SerializedName("name")
    @Expose
    val name:String,
    @SerializedName("records")
    @Expose
    val records:List<BugModelClass>,
)
