package com.isetr.tp5app.data.entity
import androidx.room.*
import com.google.gson.annotations.SerializedName


@Entity(tableName = "etudiant_table")
data class Etudiant(
    @PrimaryKey(autoGenerate = true)
    @SerializedName("cin")
    val identifiant: Int,
    @ColumnInfo(name = "email")
    @SerializedName("mail")
    val email: String,
    @ColumnInfo(name = "classe")
    @SerializedName("classe")
    var classe: String
)