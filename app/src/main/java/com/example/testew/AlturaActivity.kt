package com.example.testew

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class AlturaActivity : AppCompatActivity() {

    private lateinit var etAltura: EditText
    private lateinit var btAltura: Button
    private lateinit var peso: String

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_altura)

        etAltura = findViewById(R.id.etAltura)
        btAltura = findViewById(R.id.btAltura)

        peso = intent.getStringExtra("peso").toString()

        btAltura.setOnClickListener{
            btAlturaOnClick()
        }
    }

    private fun btAlturaOnClick() {
        //Validação
        if(etAltura.text.toString().isEmpty()){
            etAltura.error = "Informe a altura"
            return
        }
        val intent = Intent(this, GeneroActivity::class.java)
        intent.putExtra("peso", peso)
        intent.putExtra("altura", etAltura.text.toString())
        startActivity(intent)
    }
}