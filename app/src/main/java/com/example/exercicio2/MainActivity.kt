package com.example.exercicio2

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.exercicio2.databinding.ActivityMainBinding
import kotlin.math.pow

class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding= ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)
        binding.btCalc.setOnClickListener {
            calcularIMC()
        }



    }
    private fun calcularIMC() {
        val peso = binding.EditPeso.text.toString().toFloatOrNull()
        val alturaCm = binding.EditAltura.text.toString().toFloatOrNull()

        if (peso != null && alturaCm != null && peso > 0 && alturaCm > 0) {

            val alturaM = alturaCm / 100
            val imc = peso / alturaM.pow(2)

            val imcResultado = String.format("%.2f", imc)

            val imcCategoria = when {
                imc < 18.5 -> "Abaixo do peso"
                imc < 25.0 -> "Peso normal"
                imc < 30.0 -> "Sobrepeso"
                imc < 35.0 -> "Obesidade grau I"
                imc < 40.0 -> "Obesidade grau II"
                else -> "Obesidade grau III"
            }

            binding.txtResultado.text =
                "IMC: $imcResultado\nCategoria: $imcCategoria"

        } else {
            binding.txtResultado.text = "Entrada inválida"
        }
    }
}