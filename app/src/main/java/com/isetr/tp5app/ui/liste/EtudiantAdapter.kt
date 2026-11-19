package com.isetr.tp5app.ui.liste

import android.content.Context
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.isetr.tp5app.R
import com.isetr.tp5app.data.entity.Etudiant
import com.isetr.tp5app.databinding.ItemEtudiantBinding


class EtudiantAdapter(
    private val etudiants: MutableList<Etudiant>,
    private val onItemClicked: ((Etudiant) -> Unit)? = null,
    private val onItemLongClicked: ((Etudiant, Int) -> Unit)? = null,
    private val onItemUpdated: ((Etudiant) -> Unit)? = null
) : RecyclerView.Adapter<EtudiantAdapter.EtudiantViewHolder>() {

    inner class EtudiantViewHolder(val binding: ItemEtudiantBinding) :
        RecyclerView.ViewHolder(binding.root) {

        fun bind(etudiant: Etudiant) {
            binding.tvId.text = "ID : ${etudiant.identifiant}"
            binding.tvMail.text = "Mail : ${etudiant.email}"
            binding.tvClasse.text = "Classe : ${etudiant.classe}"

            binding.root.setOnClickListener {
                onItemClicked?.invoke(etudiant)
            }

            binding.root.setOnLongClickListener {
                onItemLongClicked?.invoke(etudiant, bindingAdapterPosition)
                true
            }
            binding.btnModifier.setOnClickListener {
                onItemUpdated?.invoke(etudiant)

            }

        }
    }

    fun updateList(newList: List<Etudiant>) {
        etudiants.clear()
        etudiants.addAll(newList)
        notifyDataSetChanged()
    }
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): EtudiantViewHolder {
        val binding = ItemEtudiantBinding.inflate(
            LayoutInflater.from(parent.context), parent, false
        )
        return EtudiantViewHolder(binding)
    }

    override fun onBindViewHolder(holder: EtudiantViewHolder, position: Int) {
        holder.bind(etudiants[position])
    }

    override fun getItemCount(): Int = etudiants.size


}
