
package com.example.navigationapp

import android.os.Bundle
import android.view.View
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController

class SecondFragment : Fragment(R.layout.fragment_second) {
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        val button = view.findViewById<android.widget.Button>(R.id.buttonBack)
        button.setOnClickListener {
            findNavController().navigateUp()
        }
    }
}
