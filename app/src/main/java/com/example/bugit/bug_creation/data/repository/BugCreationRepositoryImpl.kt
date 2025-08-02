package com.example.bugit.bug_creation.data.repository

import com.example.bugit.bug_creation.data.remote.BugModelClass
import com.example.bugit.bug_creation.domain.repository.BugCreationRepository
import com.example.bugit.common.ServiceAPI
import retrofit2.Response
import javax.inject.Inject

class BugCreationRepositoryImpl @Inject constructor(private val serviceAPI: ServiceAPI):BugCreationRepository
{
    override suspend fun bugCreation(bugModelClass: BugModelClass): Response<Unit> {
        return serviceAPI.bugCreation(bugModelClass)
    }
}