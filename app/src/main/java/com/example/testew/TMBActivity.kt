package com.example.testew

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class TMBActivity : AppCompatActivity() {
    private lateinit var tvTMB: TextView
    private lateinit var btSair: Button
    private lateinit var peso: String
    private lateinit var altura: String
    private lateinit var genero: String
    private lateinit var idade: String
    private lateinit var nivel: String

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_tmbactivity)

        tvTMB = findViewById(R.id.tvTMB)
        btSair = findViewById(R.id.btSair)

        peso = intent.getStringExtra("peso").toString()
        altura = intent.getStringExtra("altura").toString()
        genero = intent.getStringExtra("genero").toString()
        idade = intent.getStringExtra("idade").toString()
        nivel = intent.getStringExtra("nivel").toString()

        btSair.setOnClickListener{
            btSairOnClick()
        }

        calcularTMB()

    }

    private fun calcularTMB() {
        var result: Double

        if(genero.equals("M")){
            result = 66 +((13.7 * peso.toInt()) + (5 * (altura.toDouble() * 100)) - (6.8 * idade.toInt()))
        }else{
            result = 655 + ((9.6 * peso.toInt()) + (1.8 * (altura.toDouble() * 100)) - (4.7 * idade.toInt()))
        }

        val total = when(nivel.toInt()){
                        1 -> result * 1.2
                        2 -> result * 1.375
                        3 -> result * 1.55
                        4 -> result * 1.725
                        5 -> result * 1.9
                        else -> .00
                    }
        tvTMB.text = String.format("%.0f Kcal", total)
    }

    private fun btSairOnClick() {
        finishAffinity()
    }
}