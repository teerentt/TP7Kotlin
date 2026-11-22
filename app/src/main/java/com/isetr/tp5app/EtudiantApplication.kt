package com.isetr.tp5app

import android.app.Application
import com.isetr.tp5app.data.EtudiantDataBase
import com.isetr.tp5app.data.repository.EtudiantRepository

class EtudiantApplication: Application() {
    //initialisation de la bbase de données Room (le dao est obtenu via cette instance)
    //by lazy: garantit que la base de données est ouverte et cree une seule fois

    private val database by lazy{
        EtudiantDataBase.getDatabase(this)
    }
    val repository by lazy{
        EtudiantRepository(database.etudiantDao())
    }

}
