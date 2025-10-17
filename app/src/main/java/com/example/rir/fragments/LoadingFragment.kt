package com.example.rir.fragments

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import com.example.rir.R
import com.example.rir.fragments.ui.login.LoginFragment

class LoadingFragment : Fragment(R.layout.fragment_loading) {
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        view.setOnClickListener {
            navigateToLogin()
        }
    }

    private fun navigateToLogin() {
        parentFragmentManager.beginTransaction()
            .setReorderingAllowed(true)
            .replace(R.id.fragment_container, LoginFragment())
            .addToBackStack("login")
            .commit()
    }
}