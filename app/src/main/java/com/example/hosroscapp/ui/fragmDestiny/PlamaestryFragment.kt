package com.example.hosroscapp.ui.fragmDestiny

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import com.example.hosroscapp.R
import com.example.hosroscapp.databinding.FragmentPlamaestryBinding

class PlamaestryFragment : Fragment() {

    private var _binding : FragmentPlamaestryBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentPlamaestryBinding.inflate(layoutInflater, container, false)
        return binding.root
    }
}