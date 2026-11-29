package com.isetr.tp5app.ui.details

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.fragment.app.activityViewModels
import androidx.navigation.fragment.findNavController
import com.isetr.tp5app.EtudiantApplication
import com.isetr.tp5app.data.entity.Etudiant
import com.isetr.tp5app.databinding.FragmentDetailBinding
import com.isetr.tp5app.viewModel.EtudiantViewModel
import com.isetr.tp5app.viewModel.EtudiantViewModelFactory

class detailFragment : Fragment() {

    private val etudiantViewModel: EtudiantViewModel by activityViewModels {
        EtudiantViewModelFactory((requireActivity().application as EtudiantApplication).repository)
    }

    private var _binding: FragmentDetailBinding? = null
    private val binding get() = _binding!!
    private var currentEtudiant: Etudiant? = null

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentDetailBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // Observe selected student and fill fields
        etudiantViewModel.selectedEtudiant.observe(viewLifecycleOwner) { etudiant ->
            etudiant?.let {
                currentEtudiant = it
                binding.tvId1.text = "ID : ${it.identifiant}"
                binding.editMail.setText(it.email)
                binding.editClasse.setText(it.classe)
            }
        }


        binding.btnUpdate.setOnClickListener {
            currentEtudiant?.let { etudiant ->
                val newMail = binding.editMail.text.toString().trim()
                val newClasse = binding.editClasse.text.toString().trim()

                if (newMail.isNotEmpty() && newClasse.isNotEmpty()) {
                    etudiantViewModel.updateEtudiant(etudiant.identifiant, newClasse, newMail)
                    Toast.makeText(requireContext(), "Étudiant mis à jour", Toast.LENGTH_SHORT).show()
                } else {
                    Toast.makeText(requireContext(), "Veuillez remplir tous les champs", Toast.LENGTH_SHORT).show()
                }
            }
        }


        binding.btnDelete.setOnClickListener {
            currentEtudiant?.let { etudiant ->
                etudiantViewModel.deleteEtudiant(etudiant)
                Toast.makeText(requireContext(), "Étudiant supprimé", Toast.LENGTH_SHORT).show()
                findNavController().popBackStack() // Navigates back to ListeFragment
            }
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}