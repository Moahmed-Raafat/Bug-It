package com.example.bugit.home.data.repository

import com.example.bugit.common.ServiceAPI
import com.example.bugit.home.data.remote.BugsListModelClass
import com.example.bugit.home.domain.repository.BugListRepository
import javax.inject.Inject

class BugListRepositoryImpl @Inject constructor(private val serviceAPI: ServiceAPI): BugListRepository
{
    override suspend fun retrieveAllBugs(): List<BugsListModelClass> {
        return serviceAPI.retrieveAllBugs()
    }

}