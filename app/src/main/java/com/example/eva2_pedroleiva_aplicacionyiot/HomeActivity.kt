package com.example.eva2_pedroleiva_aplicacionyiot

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.floatingactionbutton.FloatingActionButton
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore

class HomeActivity : AppCompatActivity() {


    private lateinit var rvNoticias: RecyclerView
    private lateinit var fabAgregar: FloatingActionButton
    private lateinit var btnCerrar: Button


    private val listaNoticias = mutableListOf<Noticia>()


    private lateinit var adaptador: AdaptadorNoticiaActivity


    private val db = FirebaseFirestore.getInstance()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_home)


        rvNoticias = findViewById(R.id.rvNoticias)
        fabAgregar = findViewById(R.id.fabAgregarNoticia)
        btnCerrar = findViewById(R.id.btnCerrarSesion)


        rvNoticias.layoutManager = LinearLayoutManager(this)


        adaptador = AdaptadorNoticiaActivity(listaNoticias) { noticia ->
            verDetalle(noticia)
        }
        rvNoticias.adapter = adaptador


        fabAgregar.setOnClickListener {
            startActivity(Intent(this, AgregarNoticiaActivity::class.java))
        }


        btnCerrar.setOnClickListener {
            FirebaseAuth.getInstance().signOut()

            val intento = Intent(this, LoginActivity::class.java)
            intento.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
            startActivity(intento)
            finish()
        }
    }


    override fun onResume() {
        super.onResume()
        cargarDatos()
    }

    private fun cargarDatos() {
        db.collection("noticias")
            .get()
            .addOnSuccessListener { resultado ->
                listaNoticias.clear() //limpiar lista
                for (documento in resultado) {
                    val noticia = documento.toObject(Noticia::class.java)
                    noticia.id = documento.id
                    listaNoticias.add(noticia)
                }
                adaptador.notifyDataSetChanged()
            }
            .addOnFailureListener {
                Toast.makeText(this, "Error al cargar noticias", Toast.LENGTH_SHORT).show()
            }
    }


    private fun verDetalle(noticia: Noticia) {
        val intento = Intent(this, VerNoticiaActivity::class.java)

        intento.putExtra("titulo", noticia.titulo)
        intento.putExtra("contenido", noticia.contenido)
        intento.putExtra("autor", noticia.autor)
        intento.putExtra("fecha", noticia.fecha)
        intento.putExtra("urlImagen", noticia.urlImagen)

        startActivity(intento)
    }
}