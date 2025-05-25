package com.example.nutritrack_jimin_33557799.data.tips

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import com.example.nutritrack_jimin_33557799.data.tips.Tips

@Dao
interface TipsDao {
    @Insert
    suspend fun insertTip(tips: Tips)

    @Query("SELECT tips FROM NutriCoachTips WHERE userID  = :userId")
    fun getTipsForUser(userId: Int): List<String>
}