package com.example.parte1fragments

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ArrayAdapter
import android.widget.GridView
import androidx.fragment.app.Fragment

class GrillaFragmento : Fragment() {
    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val vista = inflater.inflate(R.layout.fragment_grilla, container, false)

        val gridView = vista.findViewById<GridView>(R.id.gridViewPaises)

        val paises = resources.getStringArray(R.array.países)

        val adapter = ArrayAdapter(requireContext(), android.R.layout.simple_list_item_1, paises)
        gridView.adapter = adapter

        return vista
    }
}