package com.example.oving4

import android.content.Context
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ArrayAdapter
import androidx.fragment.app.Fragment
import com.example.oving4.databinding.FragmentListBinding

class ItemListFragment : Fragment() {

    private var _binding: FragmentListBinding? = null
    private val binding get() = _binding!!

    interface OnItemSelectedListener {
        fun onItemSelected(position: Int)
    }

    private var callback: OnItemSelectedListener? = null

    override fun onAttach(context: Context) {
        super.onAttach(context)
        callback = context as? OnItemSelectedListener
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentListBinding.inflate(inflater, container, false)

        val items = listOf("Film 1", "Film 2", "Film 3")
        val adapter = ArrayAdapter(requireContext(), android.R.layout.simple_list_item_1, items)
        binding.itemList.adapter = adapter

        binding.itemList.setOnItemClickListener { _, _, position, _ ->
            callback?.onItemSelected(position)
        }

        return binding.root
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
