package com.example.myapplication

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import com.example.myapplication.databinding.FragmentFirstDetailBinding

class FirstDetailFragment : Fragment() {

    private var _binding: FragmentFirstDetailBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentFirstDetailBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val itemText = arguments?.getString("item_text")
        binding.textviewDetail.text = itemText ?: "No data"
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
