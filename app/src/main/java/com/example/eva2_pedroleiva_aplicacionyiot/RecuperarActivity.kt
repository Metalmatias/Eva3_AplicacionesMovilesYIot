package com.example.eva2_pedroleiva_aplicacionyiot

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import com.google.firebase.firestore.FirebaseFirestore
import kotlin.random.Random

class RecuperarActivity : AppCompatActivity() {

    private val db = FirebaseFirestore.getInstance()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_recuperar)

        val etCorreo = findViewById<EditText>(R.id.etCorreoRecuperar)
        val btnRecuperar = findViewById<Button>(R.id.btnEnviarRecuperar)
        val btnVolver = findViewById<Button>(R.id.btnVolverRecuperar)


        btnRecuperar.text = "Generar Nueva Clave"

        btnRecuperar.setOnClickListener {
            val correo = etCorreo.text.toString()

            if (correo.isNotEmpty()) {
                procesarRecuperacion(correo)
            } else {
                Toast.makeText(this, "Ingresa un correo", Toast.LENGTH_SHORT).show()
            }
        }

        btnVolver.setOnClickListener { finish() }
    }

    private fun procesarRecuperacion(correo: String) {
        val docRef = db.collection("usuarios").document(correo)

        docRef.get().addOnSuccessListener { documento ->
            if (documento.exists()) {
                val nuevaClave = "Eva3_" + Random.nextInt(1000, 9999)

                docRef.update("clave_temporal", nuevaClave)
                    .addOnSuccessListener {
                        //muestra la clave en la pantalla
                        mostrarClaveEnPantalla(nuevaClave)
                    }
                    .addOnFailureListener {
                        mostrarAlerta("Error", "No se pudo actualizar la clave")
                    }

            } else {
                mostrarAlerta("Usuario no encontrado", "El correo $correo no está registrado en nuestra base de datos.")
            }
        }.addOnFailureListener {
            mostrarAlerta("Error de conexión", "Verifique su internet")
        }
    }

    private fun mostrarClaveEnPantalla(clave: String) {
        AlertDialog.Builder(this)
            .setTitle("¡Recuperación Exitosa!")
            .setMessage("Tu nueva contraseña temporal es:\n\n$clave\n\n")
            .setPositiveButton("Ir al Login") { _, _ ->
                finish() //vuelve al login
            }
            .setCancelable(false)
            .show()
    }

    private fun mostrarAlerta(titulo: String, mensaje: String) {
        AlertDialog.Builder(this)
            .setTitle(titulo)
            .setMessage(mensaje)
            .setPositiveButton("OK", null)
            .show()
    }
}