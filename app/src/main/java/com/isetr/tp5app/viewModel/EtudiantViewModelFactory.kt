package com.isetr.tp5app.viewModel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.isetr.tp5app.data.repository.EtudiantRepository
//declaration de la classe factory, elle implemente l'interface requise par Android
class EtudiantViewModelFactory(private val repository: EtudiantRepository) : ViewModelProvider.Factory{
    //surchage de la methode 'create', cest le point d'entrée de l'objet
    // <T: ViewModel> indique cette mthode peut creer n'importe quel type de viewModel

    override fun<T: ViewModel> create(modelClass: Class<T>): T{
        //verification de type: si viewModel est bien de type EtudiantViewModel
        //isAssignableFrom retourne true si T est assignable à modelClass
        if(modelClass.isAssignableFrom(EtudiantViewModel::class.java)){
            //creation du viewModel
            @Suppress("UNCHECKED_CAST")
            return EtudiantViewModel(repository) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
        }
}

