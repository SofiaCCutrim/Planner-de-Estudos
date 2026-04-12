package com.example.plannerdeestudos

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.plannerdeestudos.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Clique nos cards
        binding.cardMatematica.setOnClickListener {
            abrirMateria("Matemática")
        }

        binding.cardHistoria.setOnClickListener {
            abrirMateria("História")
        }

        binding.cardPortugues.setOnClickListener {
            abrirMateria("Português")
        }

        binding.cardGeografia.setOnClickListener {
            abrirMateria("Geografia")
        }

        binding.cardFisica.setOnClickListener {
            abrirMateria("Física")
        }

        binding.cardQuimica.setOnClickListener {
            abrirMateria("Química")
        }

        binding.cardBiologia.setOnClickListener {
            abrirMateria("Biologia")
        }

        // Botões da barra horizontal
        binding.btnMatematica.setOnClickListener {
            abrirMateria("Matemática")
        }

        binding.btnHistoria.setOnClickListener {
            abrirMateria("História")
        }

        binding.btnPortugues.setOnClickListener {
            abrirMateria("Português")
        }

        binding.btnGeografia.setOnClickListener {
            abrirMateria("Geografia")
        }

        binding.btnFisica.setOnClickListener {
            abrirMateria("Física")
        }

        binding.btnQuimica.setOnClickListener {
            abrirMateria("Química")
        }

        binding.btnBiologia.setOnClickListener {
            abrirMateria("Biologia")
        }
    }

    private fun abrirMateria(nome: String) {
        val intent = Intent(this, MateriaActivity::class.java)
        intent.putExtra("materia_nome", nome)
        startActivity(intent)
    }
    private fun calcularProgresso(materia: String): Int {
        val prefs = getSharedPreferences("planner", MODE_PRIVATE)

        var total = 4
        var feitos = 0

        for (i in 1..4) {
            if (prefs.getBoolean("${materia}_$i", false)) {
                feitos++
            }
        }

        return (feitos * 100) / total
    }

    private fun mudarCor(textView: android.widget.TextView, progresso: Int) {
        when {
            progresso == 100 -> textView.setTextColor(android.graphics.Color.GREEN)
            progresso >= 50 -> textView.setTextColor(android.graphics.Color.MAGENTA)
            else -> textView.setTextColor(android.graphics.Color.RED)
        }
    }

    override fun onResume() {
        super.onResume()

        val progMat = calcularProgresso("Matemática")
        val progHist = calcularProgresso("História")
        val progPort = calcularProgresso("Português")
        val progGeo = calcularProgresso("Geografia")
        val progFis = calcularProgresso("Física")
        val progQui = calcularProgresso("Química")
        val progBio = calcularProgresso("Biologia")

        binding.txtMatematicaProgress.text = "$progMat%"
        binding.txtHistoriaProgress.text = "$progHist%"
        binding.txtPortuguesProgress.text = "$progPort%"
        binding.txtGeografiaProgress.text = "$progGeo%"
        binding.txtFisicaProgress.text = "$progFis%"
        binding.txtQuimicaProgress.text = "$progQui%"
        binding.txtBiologiaProgress.text = "$progBio%"

        mudarCor(binding.txtMatematicaProgress, progMat)
        mudarCor(binding.txtHistoriaProgress, progHist)
        mudarCor(binding.txtPortuguesProgress, progPort)
        mudarCor(binding.txtGeografiaProgress, progGeo)
        mudarCor(binding.txtFisicaProgress, progFis)
        mudarCor(binding.txtQuimicaProgress, progQui)
        mudarCor(binding.txtBiologiaProgress, progBio)
    }
}