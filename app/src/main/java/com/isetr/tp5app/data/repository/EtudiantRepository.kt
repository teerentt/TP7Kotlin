package com.isetr.tp5app.data.repository

import android.util.Log
import com.isetr.tp5app.data.api.RetrofitInstance
import com.isetr.tp5app.data.dao.EtudiantDao
import com.isetr.tp5app.data.entity.Etudiant

class EtudiantRepository(private val etudiantDao: EtudiantDao) {

    val allEtudiants = etudiantDao.getAllEtudiants()

    suspend fun insert(etudiant: Etudiant) {
        // 1. Save locally in Room SQLite DB
        etudiantDao.insert(etudiant)

        // 2. Send HTTP POST request to Railway API server
        try {
            val response = RetrofitInstance.api.addEtudiant(etudiant)
            if (response.isSuccessful) {
                Log.d("API_POST", "Etudiant ajouté sur le serveur avec succès")
            } else {
                Log.e("API_POST", "Erreur lors de l'ajout distant : ${response.code()}")
            }
        } catch (e: Exception) {
            Log.e("API_POST", "Erreur réseau lors de l'ajout distant", e)
        }
    }

    suspend fun delete(etudiant: Etudiant) {
        etudiantDao.delete(etudiant)
    }

    suspend fun deleteAll() {
        etudiantDao.deleteAll()
    }

    suspend fun update(identifiant: Int, nouvelleClasse: String, nouveauMail: String) {
        etudiantDao.update(identifiant, nouvelleClasse, nouveauMail)
    }
}