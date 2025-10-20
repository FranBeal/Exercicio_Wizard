package com.example.testew

import android.os.Bundle
import android.widget.ListView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class ListarActivity : AppCompatActivity() {
    private lateinit var lvNiveis: ListView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_listar)

        lvNiveis = findViewById(R.id.lvNivel)

        lvNiveis.setOnItemClickListener{parent, view, position, it ->
            val itemSelecionado = position + 1
            intent.putExtra("codRetorno", itemSelecionado)
            setResult(RESULT_OK, intent)
            finish() //mata a activity
        }
    }
}