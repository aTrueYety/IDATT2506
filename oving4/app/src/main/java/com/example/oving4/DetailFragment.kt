package com.example.oving4

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import com.example.oving4.databinding.FragmentDetailBinding

class DetailFragment : Fragment() {

    private var _binding: FragmentDetailBinding? = null
    private val binding get() = _binding!!

    private val images = listOf(
        R.drawable.film1,
        R.drawable.film2,
        R.drawable.film3
    )

    private val descriptions = listOf(
        "Beskrivelse for film 1",
        "Beskrivelse for film 2",
        "Beskrivelse for film 3"
    )

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentDetailBinding.inflate(inflater, container, false)
        return binding.root
    }

    fun updateContent(index: Int) {
        binding.imageView.setImageResource(images[index])
        binding.description.text = descriptions[index]
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
