package com.example.nutritrack_jimin_33557799.data

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.example.nutritrack_jimin_33557799.data.foodintake.FoodIntake
import com.example.nutritrack_jimin_33557799.data.foodintake.FoodIntakeDao
import com.example.nutritrack_jimin_33557799.data.genAI.TipsDao
import com.example.nutritrack_jimin_33557799.data.patient.Patient
import com.example.nutritrack_jimin_33557799.data.patient.PatientDao
import com.example.nutritrack_jimin_33557799.data.tips.Tips


@Database(entities = [Patient::class, FoodIntake::class, Tips:: class], version = 1, exportSchema = false)
abstract class AppDatabase : RoomDatabase() {

    abstract fun patientDao(): PatientDao

    abstract fun foodIntakeDao(): FoodIntakeDao

    abstract fun tipsDao(): TipsDao


    companion object{

        @Volatile
        private var INSTANCE: AppDatabase? = null

        fun getDatabase(context: Context): AppDatabase{
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "item_database"
                ).build()
                INSTANCE = instance
                instance
            }
        }
    }
}