package com.example.bugit.bug_creation.domain.repository

import com.example.bugit.bug_creation.data.remote.BugModelClass
import retrofit2.Response

interface BugCreationRepository {
    suspend fun bugCreation(bugModelClass: BugModelClass) : Response<Unit>
}