package com.isetr.tp5app.data.repository

import com.isetr.tp5app.data.dao.EtudiantDao
import com.isetr.tp5app.data.entity.Etudiant

class EtudiantRepository(private val etudiantDao: EtudiantDao) {

    //la live data de la liste complete est recuperee directement du dao
    val allEtudiants = etudiantDao.getAllEtudiants()

    //les operations qui modifient les données sont suspendues (coroutines)
    suspend fun insert(etudiant: Etudiant) {
        etudiantDao.insert(etudiant)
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

