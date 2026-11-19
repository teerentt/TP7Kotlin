package com.isetr.tp5app.data.dao

import androidx.lifecycle.LiveData
import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.isetr.tp5app.data.entity.Etudiant

@Dao
interface EtudiantDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(etudiant: Etudiant)

    @Delete
    suspend fun delete(etudiant: Etudiant)

    @Query("SELECT * FROM etudiant_table ORDER BY identifiant ASC")
    fun getAllEtudiants(): LiveData<List<Etudiant>>

    @Query("DELETE FROM etudiant_table")
    suspend fun deleteAll()

    @Query("UPDATE etudiant_table SET classe = :nouvelleClasse, email = :nouveauMail WHERE identifiant = :identifiant")
    suspend fun update(identifiant: Int, nouvelleClasse: String, nouveauMail: String)
}
