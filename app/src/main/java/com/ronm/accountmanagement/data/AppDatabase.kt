package com.ronm.accountmanagement.data

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase


@Database(entities = [User::class], version = 1, exportSchema = false)
abstract class AppDatabase : RoomDatabase() {
    abstract fun userDao() : UserDao
}

private var instance: AppDatabase? = null

fun Context.appDatabase(): AppDatabase {
    val oldInstance = instance
    if(oldInstance != null) return oldInstance

    val newInstance = Room.databaseBuilder(applicationContext, AppDatabase::class.java, "app_database").build()
    instance = newInstance
    return newInstance
}