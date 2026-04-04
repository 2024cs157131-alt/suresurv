package com.earn.surveys.MobiEarn.utils

import androidx.room.TypeConverter
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken
import com.earn.surveys.MobiEarn.domain.models.user.SurveyTaken

class Converters {
    private val gson = Gson()
    private val listType = object : TypeToken<List<SurveyTaken>>() {}.type

    @TypeConverter
    fun listMyModelToJsonStr(listMyModel: List<SurveyTaken>?): String? {
        return gson.toJson(listMyModel)
    }

    @TypeConverter
    fun jsonStrToListMyModel(jsonStr: String?): List<SurveyTaken>? {
        return jsonStr?.let { gson.fromJson(it, listType) }
    }
}
