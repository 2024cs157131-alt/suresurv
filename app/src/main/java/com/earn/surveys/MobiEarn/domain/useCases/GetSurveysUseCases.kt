package com.earn.surveys.MobiEarn.domain.useCases

import com.earn.surveys.MobiEarn.domain.models.WaziSurveys
import com.earn.surveys.MobiEarn.domain.repository.GetSurveysRepository
import com.earn.surveys.MobiEarn.utils.Resource
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import retrofit2.HttpException
import java.io.IOException
import javax.inject.Inject

class GetSurveysUseCases @Inject constructor(private val getSurveysRepository: GetSurveysRepository) {
    operator fun invoke(): Flow<Resource<WaziSurveys>> = flow {
        try {
            emit(Resource.Loading(true))
            val remoteData = getSurveysRepository.getSurveys()
            emit(Resource.Success(remoteData))
            emit(Resource.Loading(false))
        } catch (e: IOException) {
            emit(Resource.Error("Check your internet connection"))
            emit(Resource.Loading(false))
        } catch (e: HttpException) {
            emit(Resource.Error(e.localizedMessage ?: "Unexpected error occurred"))
            emit(Resource.Loading(false))
        }
    }
}