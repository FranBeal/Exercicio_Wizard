package com.example.testew

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {
    private lateinit var etPeso: EditText
    private lateinit var btPeso: Button


   override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        etPeso = findViewById(R.id.etPeso)
        btPeso = findViewById(R.id.btPeso)

       btPeso.setOnClickListener{
           btPesoOnClick()
       }

    }

    private fun btPesoOnClick() {
        //Validação
        if(etPeso.text.toString().isEmpty()){
            etPeso.error = "Informe o peso" //Toast.makeText(this, "Informe o peso", Toast.LENGTH_SHORT).show()
            return
        }

        //val peso = etPeso.text.toString().toDouble()
        val intent = Intent(this, AlturaActivity::class.java)
        intent.putExtra("peso", etPeso.text.toString())
        startActivity(intent)
    }
}