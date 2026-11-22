package com.isetr.tp5app.viewModel

import android.util.Log
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.isetr.tp5app.data.api.RetrofitInstance
import com.isetr.tp5app.data.entity.Etudiant
import com.isetr.tp5app.data.repository.EtudiantRepository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

class EtudiantViewModel(private val repository: EtudiantRepository) : ViewModel() {
    val allEtudiants: LiveData<List<Etudiant>> = repository.allEtudiants

    private val _etudiants = MutableLiveData<List<Etudiant>>()
    private val _selectedEtudiant = MutableLiveData<Etudiant?>()
    private val _errorMessage = MutableLiveData<String?>()
    val selectedEtudiant: LiveData<Etudiant?> = _selectedEtudiant
    val errorMessage: LiveData<String?> = _errorMessage

    fun selectionnerEtudiant(etudiant: Etudiant) {
        _selectedEtudiant.value = etudiant
    }

    fun insertEtudiant(etudiant: Etudiant) =  viewModelScope.launch(Dispatchers.IO) {
        repository.insert(etudiant)
    }

    fun deleteEtudiant(etudiant: Etudiant) = viewModelScope.launch {
        repository.delete(etudiant)
    }

    fun updateEtudiant(identifiant: Int, classe: String, mail: String) = viewModelScope.launch {
        repository.update(identifiant, classe, mail)
    }

    private fun getAllEtudiant() {
        _errorMessage.postValue(null)
        //Lancer le coroutine pour le travail resaeu sur le thread I/O
        viewModelScope.launch(Dispatchers.IO) {
            try {
                val response = RetrofitInstance.api.getEtudiants()
                val errorMsg = "Erreur de server: ${response.code()}"
                if(response.isSuccessful && response.body()!= null){
                    val etudiantsList=response.body()!!
                    if(etudiantsList.isNotEmpty()){
                        Log.d("API_CALL","liste etudiant trouvee")
                        //mettre a jour la liste dans le livedata
                        _etudiants.postValue(etudiantsList)
                        _errorMessage.postValue(null)
                    }else{
                        Log.d("API_CALL","Aucun etudiant trouve")
                        _etudiants.postValue(mutableListOf())
                        _errorMessage.postValue("Aucun etudiant trouve")

                    }
                }else{
                    _errorMessage.postValue(errorMsg)
                    _etudiants.postValue(mutableListOf())
                    Log.e("API_CALL",errorMsg)
                }

            }catch (e: Exception){
                val errorMsg="Erreur de connexion:"
                _errorMessage.postValue(errorMsg)
                _etudiants.postValue(mutableListOf())
                Log.e("API_CALL","Erreur de reseau ${e.message}",e)
            }
        }
    }
}





