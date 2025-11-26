package com.example.eva2_pedroleiva_aplicacionyiot

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.google.firebase.firestore.FirebaseFirestore
import java.util.Date

class AgregarNoticiaActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_agregar_noticia)


        val etTitulo = findViewById<EditText>(R.id.etTituloNoticia)
        val etUrl = findViewById<EditText>(R.id.etUrlImagen)
        val etContenido = findViewById<EditText>(R.id.etContenidoNoticia)
        val etAutor = findViewById<EditText>(R.id.etAutorNoticia)
        val btnGuardar = findViewById<Button>(R.id.btnGuardarNoticia)

        btnGuardar.setOnClickListener {
            val titulo = etTitulo.text.toString()
            val contenido = etContenido.text.toString()
            val autor = etAutor.text.toString()
            val urlImagen = etUrl.text.toString()

            if (titulo.isNotEmpty() && contenido.isNotEmpty()) {

                val nuevaNoticia = hashMapOf(
                    "titulo" to titulo,
                    "contenido" to contenido,
                    "autor" to autor,
                    "fecha" to Date().toString(),
                    "urlImagen" to urlImagen,
                    "resumen" to contenido.take(50) + "..."
                )

                FirebaseFirestore.getInstance().collection("noticias")
                    .add(nuevaNoticia)
                    .addOnSuccessListener {
                        Toast.makeText(this, "Noticia agregada", Toast.LENGTH_SHORT).show()
                        finish()
                    }
                    .addOnFailureListener {
                        Toast.makeText(this, "Error al guardar", Toast.LENGTH_SHORT).show()
                    }
            } else {
                Toast.makeText(this, "Falta título o contenido", Toast.LENGTH_SHORT).show()
            }
        }
    }
}