package com.earn.surveys.MobiEarn.di

import android.content.Context
import androidx.room.Room
import com.earn.surveys.MobiEarn.data.local.UserDao
import com.earn.surveys.MobiEarn.data.remote.KuaSurveysApi
import com.earn.surveys.MobiEarn.data.remote.repository.GetSurveysRepositoryImpl
import com.earn.surveys.MobiEarn.domain.repository.GetSurveysRepository
import com.earn.surveys.MobiEarn.data.local.UwaziRoomDatabase
import com.earn.surveys.MobiEarn.data.local.repository.SharedPreferenceDatastoreRepositoryImpl
import com.earn.surveys.MobiEarn.data.local.repository.UwaziRoomDatabaseRepositoryImpl
import com.earn.surveys.MobiEarn.domain.repository.SharedPreferencesDatastoreRepository
import com.earn.surveys.MobiEarn.domain.repository.RoomDatabaseRepository
import com.earn.surveys.MobiEarn.utils.Constants
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import retrofit2.Retrofit
import retrofit2.converter.moshi.MoshiConverterFactory
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object KuaSurveysModule {

    @Provides
    @Singleton
    fun providesSurveysApi(): KuaSurveysApi =
        Retrofit.Builder().baseUrl(Constants.BASE_URL)
        .addConverterFactory(MoshiConverterFactory.create()).build()
        .create(KuaSurveysApi::class.java)

    @Provides
    @Singleton
    fun providesSurveysRepository(api: KuaSurveysApi): GetSurveysRepository =
        GetSurveysRepositoryImpl(api)

    @Provides
    @Singleton
    fun providesRoomDatabase(@ApplicationContext context: Context):
            UwaziRoomDatabase =
        Room.databaseBuilder(context, UwaziRoomDatabase::class.java, "Surveys.db")
            .addMigrations(UwaziRoomDatabase.MIGRATION_1_2)
            .build()

    @Provides
    @Singleton
    fun providesRoomDataBaseDao(roomDatabase: UwaziRoomDatabase):
            UserDao = roomDatabase.userDao

    @Provides
    @Singleton
    fun providesRoomDatabaseRepository(userDao: UserDao):
            RoomDatabaseRepository = UwaziRoomDatabaseRepositoryImpl(userDao)

    @Provides
    @Singleton
    fun providesSharedPreferenceDataStoreRepository(@ApplicationContext context: Context):
            SharedPreferencesDatastoreRepository = SharedPreferenceDatastoreRepositoryImpl(context)
}
