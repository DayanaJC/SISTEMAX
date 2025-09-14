package com.example.miappsistemax.ui.home

import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.EditText
import android.widget.ProgressBar
import android.widget.TextView
import android.widget.Toast
import androidx.fragment.app.Fragment
import com.example.miappsistemax.R
import com.example.miappsistemax.ui.second.ResultActivity

class HomeFragment : Fragment() {

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_home, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        val editTextName = view.findViewById<EditText>(R.id.editTextName)
        val btnShowToast = view.findViewById<Button>(R.id.btnShowToast)
        val btnGoSecond = view.findViewById<Button>(R.id.btnGoSecond)

        // 🔹 Título para rendimiento
        val tvTitulo = view.findViewById<TextView>(R.id.tvTituloRendimiento)
        val progressBar = view.findViewById<ProgressBar>(R.id.progressBar)
        val btnToggle = view.findViewById<Button>(R.id.btnToggleProgress)

        btnShowToast.setOnClickListener {
            val name = editTextName.text.toString().trim()
            if (name.isEmpty()) {
                Toast.makeText(requireContext(), "Ingresa tu nombre primero", Toast.LENGTH_SHORT).show()
            } else {
                Toast.makeText(requireContext(), "Hola $name, Bienvenido a SISTEMAX", Toast.LENGTH_LONG).show()
                tvTitulo.text = "Rendimiento del trabajador: $name"
            }
        }

        //  Abre la segunda pantalla y envía el nombre
        btnGoSecond.setOnClickListener {
            val name = editTextName.text.toString().trim()
            val intent = Intent(requireContext(), ResultActivity::class.java)
            intent.putExtra("nombre", name) // <- clave "nombre" coincide con ResultActivity
            startActivity(intent)
        }

        //  Mostrar / ocultar la barra de progreso
        btnToggle.setOnClickListener {
            progressBar.visibility = if (progressBar.visibility == View.VISIBLE) View.GONE else View.VISIBLE
        }
    }
}
