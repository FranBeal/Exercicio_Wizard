package com.example.testew

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import androidx.activity.enableEdgeToEdge
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class AtividadeFisicaActivity : AppCompatActivity() {

    private lateinit var etNivel: EditText
    private lateinit var btPesquisar: Button
    private lateinit var btNivel: Button
    private lateinit var peso: String
    private lateinit var altura: String
    private lateinit var genero: String
    private lateinit var idade: String

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_atividade_fisica)

        etNivel = findViewById(R.id.etNivel)
        btPesquisar = findViewById(R.id.btPesquisar)
        btNivel = findViewById(R.id.btNivel)

        peso = intent.getStringExtra("peso").toString()
        altura = intent.getStringExtra("altura").toString()
        genero = intent.getStringExtra("genero").toString()
        idade = intent.getStringExtra("idade").toString()

        btPesquisar.setOnClickListener{
            btPesquisarOnClick()
        }

        btNivel.setOnClickListener{
            btNivelOnClick()
        }

    }

    private fun btNivelOnClick() {
        //Validação
        if(etNivel.text.toString().isEmpty() ){
            etNivel.error = "Informe o nível de atividade física"
            return
        }

        val niv = etNivel.text.toString().toInt()

        if(niv < 1 || niv > 5 ){
            etNivel.error = "O nível deve estar entre 1 e 5"
            return
        }

        val intent = Intent(this, TMBActivity::class.java)
        intent.putExtra("peso", peso)
        intent.putExtra("altura", altura)
        intent.putExtra("genero", genero)
        intent.putExtra("idade", idade)
        intent.putExtra("nivel", etNivel.text.toString())
        startActivity(intent)
    }

    private fun btPesquisarOnClick() {
        val intent = Intent(this, ListarActivity::class.java)
        getResult.launch(intent)
    }

    private val getResult = registerForActivityResult(
        ActivityResultContracts.StartActivityForResult()
    ) { it ->
        if (it.resultCode == RESULT_OK){
            val codRetorno = it.data?.getIntExtra("codRetorno", 0)
            etNivel.setText(codRetorno.toString())
        }
    }
}