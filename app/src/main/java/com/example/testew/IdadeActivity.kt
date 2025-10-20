package com.example.testew

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class IdadeActivity : AppCompatActivity() {

    private lateinit var etIdade: EditText
    private lateinit var btIdade: Button
    private lateinit var peso: String
    private lateinit var altura: String
    private lateinit var genero: String

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_idade)

        etIdade = findViewById(R.id.etIdade)
        btIdade = findViewById(R.id.btIdade)

        peso = intent.getStringExtra("peso").toString()
        altura = intent.getStringExtra("altura").toString()
        genero = intent.getStringExtra("genero").toString()

        btIdade.setOnClickListener{
            btIdadeOnClick()
        }
    }

    private fun btIdadeOnClick() {
        //Validação
        if(etIdade.text.toString().isEmpty() ){
            etIdade.error = "Informe a idade"
            return
        }

        val intent = Intent(this, AtividadeFisicaActivity::class.java)
        intent.putExtra("peso", peso)
        intent.putExtra("altura", altura)
        intent.putExtra("genero", genero)
        intent.putExtra("idade", etIdade.text.toString())
        startActivity(intent)
    }
}