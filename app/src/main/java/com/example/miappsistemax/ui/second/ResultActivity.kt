package com.example.miappsistemax.ui.second

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.example.miappsistemax.R

class ResultActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_result) // <- Asegúrate que exista este layout

        val nombre = intent.getStringExtra("nombre") ?: "Trabajador"
        val tvNombre = findViewById<TextView>(R.id.tvNombre)
        val btnAbrirGoogle = findViewById<Button>(R.id.btnAbrirGoogle)

        tvNombre.text = "Bienvenido, $nombre"

        btnAbrirGoogle.setOnClickListener {
            val queryUrl = Uri.parse("https://www.google.com/search?q=$nombre")
            val intent = Intent(Intent.ACTION_VIEW, queryUrl)
            startActivity(intent)
        }
    }
}
