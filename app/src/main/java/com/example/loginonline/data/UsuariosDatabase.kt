package com.example.loginonline.data

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import kotlinx.serialization.Contextual

@Database(entities = [User::class], version = 1, exportSchema = false)
public abstract class UsuariosDatabase : RoomDatabase() {

    abstract fun userDAO() : UserDao

    companion object{
        @Volatile
        private var Instance: UsuariosDatabase? = null

        fun getDatabase(context: Context): UsuariosDatabase{
            return Instance?: synchronized(this) {
                Room.databaseBuilder(context, UsuariosDatabase::class.java, "user_database")
                    .fallbackToDestructiveMigration()
                    .build()
                    .also { Instance = it }
            }
        }
    }
}