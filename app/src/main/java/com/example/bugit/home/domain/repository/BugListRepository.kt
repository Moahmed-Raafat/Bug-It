package com.example.bugit.home.domain.repository

import com.example.bugit.home.data.remote.BugsListModelClass

interface BugListRepository {
    suspend fun retrieveAllBugs() : List<BugsListModelClass>
}