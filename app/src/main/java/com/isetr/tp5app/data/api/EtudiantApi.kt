package com.isetr.tp5app.data.api

import com.isetr.tp5app.data.entity.Etudiant
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.POST

interface EtudiantApi {

    // Une requête GET pour récupérer la liste des étudiants
    @GET("api/etudiants")
    suspend fun getEtudiants(): Response<List<Etudiant>>

    //@POST pour ajouter un etudiant
    // on envoie l'objet Etudiant dans le corps de la requete (@Body)
    @POST("api/addEtudiant")
    suspend fun addEtudiant(@Body etudiant: Etudiant): Response<Etudiant>
}



