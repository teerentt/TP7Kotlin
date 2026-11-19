package com.isetr.tp5app.ui.ajout

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.fragment.app.activityViewModels
import androidx.navigation.fragment.findNavController
import com.isetr.tp5app.EtudiantApplication
import com.isetr.tp5app.R
import com.isetr.tp5app.data.entity.Etudiant
import com.isetr.tp5app.databinding.FragmentAjoutBinding
import com.isetr.tp5app.viewModel.EtudiantViewModel
import com.isetr.tp5app.viewModel.EtudiantViewModelFactory

class AjoutFragment : Fragment() {

    private var _binding: FragmentAjoutBinding? = null

    // This property is only valid between onCreateView and
    // onDestroyView.
    private val binding get() = _binding!!
    private val etudiantViewModel: EtudiantViewModel by activityViewModels {
        EtudiantViewModelFactory((requireActivity().application as EtudiantApplication).repository)
    }

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {

        _binding = FragmentAjoutBinding.inflate(inflater, container, false)
        val root: View = binding.root

        val textView: TextView = binding.textAjout
        textView.text = "Ajout d\'un Etudiant"

        return root
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }

    fun ajouterEtudiant() {
        val etudiantID = binding.etudID.text.toString()
        val etudiantMail = binding.etudMail.text.toString()
        val etudiantClasse = binding.etudClasse.text.toString()

        if (etudiantID.isEmpty()) {
            Toast.makeText(
                requireContext(), "Veuillez entrer un identifiant",
                Toast.LENGTH_SHORT
            ).show()
            return
        }
        val etudiant = Etudiant(etudiantID.toInt(), etudiantMail, etudiantClasse)
        Toast.makeText(
            requireContext(), "L\'étudiant ${etudiant.email} a été ajouté",
            Toast.LENGTH_SHORT
        ).show()
        etudiantViewModel.insertEtudiant(etudiant)
        findNavController().navigate(R.id.action_nav_ajout_to_nav_liste)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        binding.btnAjouter.setOnClickListener {
            ajouterEtudiant()
        }
    }
}