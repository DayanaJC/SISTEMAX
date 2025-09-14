package com.example.miappsistemax.ui.slideshow

import android.animation.ObjectAnimator
import android.content.Context
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.fragment.app.Fragment
import com.example.miappsistemax.R

class SlideshowFragment : Fragment() {

    companion object {
        const val PREFS_NAME = "sistemax_prefs"
        const val KEY_INDICADOR = "indicador"
    }

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val root = inflater.inflate(R.layout.fragment_slideshow, container, false)

        val textView: TextView = root.findViewById(R.id.text_slideshow)

        // Recuperar el valor guardado
        val prefs = requireContext().getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
        val indicador = prefs.getString(KEY_INDICADOR, "Sin datos")

        textView.text = "Indicador actual: $indicador"

        return root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // Animación de círculo
        val circle = view.findViewById<View>(R.id.circleView)
        val anim = ObjectAnimator.ofFloat(circle, "translationX", -100f, 100f)
        anim.duration = 1000
        anim.repeatCount = ObjectAnimator.INFINITE
        anim.repeatMode = ObjectAnimator.REVERSE
        anim.start()
    }
}
