package com.example.bugit.home.domain.use_case

import com.example.bugit.common.Resource
import com.example.bugit.home.data.remote.BugsListModelClass
import com.example.bugit.home.domain.repository.BugListRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import retrofit2.HttpException
import java.io.IOException
import javax.inject.Inject

class BugListUseCase @Inject constructor(private val bugListRepository: BugListRepository)
{
    operator fun invoke(): Flow<Resource<List<BugsListModelClass>>> = flow {
        try {
            emit(Resource.Loading())
            val bugsListResponse:List<BugsListModelClass> = bugListRepository.retrieveAllBugs()
            emit(Resource.Success(bugsListResponse))
        }
        catch ( e : HttpException)
        {
            emit(Resource.Error("an unexpected error occurred"))
        }
        catch (e : IOException)
        {
            emit(Resource.Error("could not reach the server . check your internet connection"))
        }

    }
}