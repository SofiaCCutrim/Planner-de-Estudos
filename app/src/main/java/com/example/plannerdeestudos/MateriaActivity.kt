package com.example.plannerdeestudos

import android.content.Context
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.plannerdeestudos.databinding.ActivityMateriaBinding


class MateriaActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMateriaBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityMateriaBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val materia = intent.getStringExtra("materia_nome") ?: "Matéria"
        binding.txtTitulo.text = materia

        binding.btnBack.setOnClickListener { finish() }

        val prefs = getSharedPreferences("planner", Context.MODE_PRIVATE)

        // Restaurar estado
        binding.check1.isChecked = prefs.getBoolean("${materia}_1", false)
        binding.check2.isChecked = prefs.getBoolean("${materia}_2", false)
        binding.check3.isChecked = prefs.getBoolean("${materia}_3", false)
        binding.check4.isChecked = prefs.getBoolean("${materia}_4", false)

        // Listeners
        binding.check1.setOnCheckedChangeListener { _, isChecked ->
            salvar(prefs, materia, "1", isChecked)
        }

        binding.check2.setOnCheckedChangeListener { _, isChecked ->
            salvar(prefs, materia, "2", isChecked)
        }

        binding.check3.setOnCheckedChangeListener { _, isChecked ->
            salvar(prefs, materia, "3", isChecked)
        }

        binding.check4.setOnCheckedChangeListener { _, isChecked ->
            salvar(prefs, materia, "4", isChecked)
        }
    }

    private fun salvar(prefs: android.content.SharedPreferences, materia: String, topico: String, valor: Boolean) {
        prefs.edit().putBoolean("${materia}_$topico", valor).apply()
        Toast.makeText(this, "Progresso salvo!", Toast.LENGTH_SHORT).show()
    }
}

