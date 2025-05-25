package com.example.nutritrack_jimin_33557799.data.genAI

import android.content.Context
import com.example.nutritrack_jimin_33557799.data.AppDatabase


class TipsRepository(applicationContext: Context) {
    val database = AppDatabase.getDatabase(applicationContext)
    val tipsDao = database.tipsDao()

    suspend fun insertTip(tip: Tips) = tipsDao.insertTip(tip)
    fun getTipsForUser(userId: Int) = tipsDao.getTipsForUser(userId)
}