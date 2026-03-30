package com.earn.surveys.MobiEarn.utils

import androidx.room.TypeConverter
import com.squareup.moshi.JsonAdapter
import com.squareup.moshi.Moshi
import com.squareup.moshi.Types
import com.earn.surveys.MobiEarn.domain.models.user.SurveyTaken
import java.lang.reflect.ParameterizedType


class Converters {
    private val moshi = Moshi.Builder().build()
    private val listMyData : ParameterizedType = Types.newParameterizedType(List::class.java, SurveyTaken::class.java)
    private val jsonAdapter: JsonAdapter<List<SurveyTaken>> = moshi.adapter(listMyData)

    @TypeConverter
    fun listMyModelToJsonStr(listMyModel: List<SurveyTaken>?): String? {
        return jsonAdapter.toJson(listMyModel)
    }

    @TypeConverter
    fun jsonStrToListMyModel(jsonStr: String?): List<SurveyTaken>? {
        return jsonStr?.let { jsonAdapter.fromJson(jsonStr) }
    }

}
