package com.example.rir.fragments

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import com.example.rir.R

class SelectionFragment : Fragment(R.layout.fragment_selection) {
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        view.setOnClickListener {
            navigateToConcert()
        }
    }

    private fun navigateToConcert() {
        parentFragmentManager.beginTransaction()
            .setReorderingAllowed(true)
            .replace(R.id.fragment_container, ConcertFragment())
            .addToBackStack("concert")
            .commit()
    }
}