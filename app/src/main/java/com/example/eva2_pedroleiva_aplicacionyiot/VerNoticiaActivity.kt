package com.example.eva2_pedroleiva_aplicacionyiot

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class VerNoticiaActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_ver_noticia)

        val tvTitulo = findViewById<TextView>(R.id.tvDetalleTitulo)
        val tvAutorFecha = findViewById<TextView>(R.id.tvDetalleAutorFecha)
        val tvContenido = findViewById<TextView>(R.id.tvDetalleContenido)
        val btnVolver = findViewById<Button>(R.id.btnVolverDetalle)

        val titulo = intent.getStringExtra("titulo") ?: ""
        val contenido = intent.getStringExtra("contenido") ?: ""
        val autor = intent.getStringExtra("autor") ?: ""
        val fecha = intent.getStringExtra("fecha") ?: ""

        tvTitulo.text = titulo
        tvContenido.text = contenido
        tvAutorFecha.text = "Por $autor | $fecha"

        btnVolver.setOnClickListener { finish() }
    }
}