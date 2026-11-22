package com.isetr.tp5app.ui.liste

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.appcompat.app.AlertDialog
import androidx.fragment.app.Fragment
import androidx.fragment.app.activityViewModels
import androidx.lifecycle.Observer
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.isetr.tp5app.EtudiantApplication
import com.isetr.tp5app.R
import com.isetr.tp5app.data.entity.Etudiant
import com.isetr.tp5app.databinding.DialogEditDetailsBinding
import com.isetr.tp5app.databinding.FragmentListeBinding
import com.isetr.tp5app.viewModel.EtudiantViewModel
import com.isetr.tp5app.viewModel.EtudiantViewModelFactory

class ListeFragment : Fragment() {

    private val etudiantViewModel: EtudiantViewModel by activityViewModels {
        EtudiantViewModelFactory((requireActivity().application as EtudiantApplication).repository)
    }

    private var _binding: FragmentListeBinding? = null
    private val binding get() = _binding!!
    private lateinit var etudiantAdapter: EtudiantAdapter

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentListeBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }

    private fun showEditDialog(etudiant: Etudiant) {
        val dialogBinding = DialogEditDetailsBinding.inflate(layoutInflater)

        dialogBinding.editMail.setText(etudiant.email)
        dialogBinding.editText.setText(etudiant.classe)

        val dialog = AlertDialog.Builder(requireContext())
            .setView(dialogBinding.root)
            .create()

        dialogBinding.buttonSauvegarder.setOnClickListener {
            val newMail = dialogBinding.editMail.text.toString().trim()
            val newClasse = dialogBinding.editText.text.toString().trim()

            if (newMail.isNotEmpty() && newClasse.isNotEmpty()) {
                etudiantViewModel.updateEtudiant(etudiant.identifiant, newClasse, newMail)
                Toast.makeText(requireContext(), "Étudiant mis à jour avec succès", Toast.LENGTH_SHORT).show()
                dialog.dismiss()
            } else {
                Toast.makeText(requireContext(), "Veuillez remplir tous les champs", Toast.LENGTH_SHORT).show()
            }
        }

        dialogBinding.buttonAnnuler.setOnClickListener {
            dialog.dismiss()
        }

        dialog.show()
    }

    private fun showDeleteConfirmationDialog(etudiant: Etudiant) {
        AlertDialog.Builder(requireContext())
            .setTitle("Suppression")
            .setMessage("Voulez-vous vraiment supprimer l'étudiant ${etudiant.email} ?")
            .setPositiveButton("Supprimer") { _, _ ->
                // Suppression en base de données Room via le ViewModel
                etudiantViewModel.deleteEtudiant(etudiant)
                Toast.makeText(requireContext(), "Étudiant supprimé", Toast.LENGTH_SHORT).show()
            }
            .setNegativeButton("Annuler", null)
            .show()
    }

    private fun setupRecyclerView() {
        val recyclerView: RecyclerView = binding.recycleView
        recyclerView.layoutManager = LinearLayoutManager(requireContext())
        recyclerView.setHasFixedSize(true)

        etudiantAdapter = EtudiantAdapter(
            mutableListOf(),
            onItemClicked = { etudiant ->
                etudiantViewModel.selectionnerEtudiant(etudiant)
                findNavController().navigate(R.id.action_nav_liste_to_nav_detail)
            },
            onItemLongClicked = { etudiant, _ ->
                // Déclencheur du clic long -> Affiche la confirmation de suppression
                showDeleteConfirmationDialog(etudiant)
            },
            onItemUpdated = { etudiant ->
                showEditDialog(etudiant)
            }
        )
        recyclerView.adapter = etudiantAdapter
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        setupRecyclerView()

        etudiantViewModel.allEtudiants.observe(viewLifecycleOwner) { nouvelleListe ->
            etudiantAdapter.updateList(nouvelleListe)
        }
    }
    private fun observeLiveData() {
        //Observation des données (recycle view)
        etudiantViewModel.allEtudiants.observe(viewLifecycleOwner, Observer { etudiants ->
            etudiantAdapter.updateList(etudiants)
            //si on a des données, on affiche la liste et on masque le texte d'erreur
            if (etudiants.isNotEmpty()) {
                binding.recycleView.visibility = View.VISIBLE
                binding.textError.visibility = View.GONE
            } else if (etudiantViewModel.errorMessage.value == null) {
                //si la liste est vide, affiche le message "aucun etudiant trouve "
                binding.textError.text = "Aucun etudiant trouve"
                binding.textError.visibility = View.VISIBLE
                binding.recycleView.visibility = View.GONE
            }
        })
        //observation des erreurs
        etudiantViewModel.errorMessage.observe(viewLifecycleOwner, Observer { errorMessage ->
            if (errorMessage != null) {
                binding.textError.text = errorMessage
                binding.textError.visibility = View.VISIBLE
                binding.recycleView.visibility = View.GONE
            } else {
                binding.textError.visibility = View.GONE
            }
        })
    }
}
