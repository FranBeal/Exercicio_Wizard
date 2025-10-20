package com.example.testew

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class GeneroActivity : AppCompatActivity() {

    private lateinit var etGenero: EditText
    private lateinit var btGenero: Button
    private lateinit var peso: String
    private lateinit var altura: String

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_genero)

        etGenero = findViewById(R.id.etGenero)
        btGenero = findViewById(R.id.btGenero)

        peso = intent.getStringExtra("peso").toString()
        altura = intent.getStringExtra("altura").toString()

        btGenero.setOnClickListener{
            btGeneroOnClick()
        }
    }

    private fun btGeneroOnClick() {
        //Validação
        if(etGenero.text.toString().isEmpty() ||
            (etGenero.text.toString() != "M" && etGenero.text.toString() != "F")){
            etGenero.error = "Informe M para masculino ou F para feminino"
            return
        }

        val intent = Intent(this, IdadeActivity::class.java)
        intent.putExtra("peso", peso)
        intent.putExtra("altura", altura)
        intent.putExtra("genero", etGenero.text.toString())
        startActivity(intent)
    }
}