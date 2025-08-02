package com.example.bugit.bug_creation.domain.use_case

import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import com.example.bugit.R
import com.example.bugit.bug_creation.data.remote.BugModelClass
import com.example.bugit.bug_creation.data.remote.InvalidBugBodyException
import com.example.bugit.bug_creation.domain.repository.BugCreationRepository
import com.example.bugit.common.Resource
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import retrofit2.HttpException
import java.io.IOException
import javax.inject.Inject

class BugCreationUseCase @Inject constructor(private val bugCreationRepository: BugCreationRepository)
{
    operator fun invoke(bugModelClass: BugModelClass): Flow<Resource<Boolean>> = flow {
        try {

            if(bugModelClass.title.isBlank())
            {
                throw InvalidBugBodyException("Title can not be empty")
            }

            if(bugModelClass.description.isBlank())
            {
                throw InvalidBugBodyException("Description can not be empty")
            }

            emit(Resource.Loading())
            val response = bugCreationRepository.bugCreation(bugModelClass)
            if (response.isSuccessful) {
                emit(Resource.Success(true))
            } else {
                emit(Resource.Error("Server returned error: ${response.code()}"))
            }


        }
        catch (e: InvalidBugBodyException)
        {
            emit(Resource.Error(e.message ?: "Invalid notification body"))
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