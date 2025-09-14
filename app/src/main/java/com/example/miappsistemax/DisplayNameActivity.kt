package com.example.miappsistemax

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.miappsistemax.databinding.ActivityDisplayNameBinding

class DisplayNameActivity : AppCompatActivity() {
    private lateinit var binding: ActivityDisplayNameBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityDisplayNameBinding.inflate(layoutInflater)
        setContentView(binding.root)

        supportActionBar?.title = "Perfil - SISTEMAX"

        val name = intent.getStringExtra("nombre") ?: "Empleado"
        binding.tvName.text = name
    }
}
