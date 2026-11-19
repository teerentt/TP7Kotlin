package com.isetr.tp5app.data

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.isetr.tp5app.data.entity.Etudiant
import com.isetr.tp5app.data.dao.EtudiantDao


@Database(entities = [Etudiant::class], version = 1, exportSchema = false)
abstract class EtudiantDataBase : RoomDatabase() {
    abstract fun etudiantDao(): EtudiantDao
    companion object {
        //singleton
        @Volatile
        private var INSTANCE: EtudiantDataBase? = null
        //factory method
        fun getDatabase(context: Context): EtudiantDataBase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    EtudiantDataBase::class.java,
                    "etudiant_database"
                ).build()
                INSTANCE = instance
                //retourner l'instance cree
                instance
            }
        }
    }
}