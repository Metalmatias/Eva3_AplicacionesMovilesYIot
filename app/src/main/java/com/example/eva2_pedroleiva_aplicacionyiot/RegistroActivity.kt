package com.example.eva2_pedroleiva_aplicacionyiot

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore

class RegistroActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_registro)

        // Referencias
        val etNombre = findViewById<EditText>(R.id.etNombreRegistro)
        val etCorreo = findViewById<EditText>(R.id.etCorreoRegistro)
        val etClave = findViewById<EditText>(R.id.etClaveRegistro)
        val btnRegistrar = findViewById<Button>(R.id.btnRegistrar)
        val btnVolver = findViewById<Button>(R.id.btnVolverRegistro)

        btnRegistrar.setOnClickListener {
            val nombre = etNombre.text.toString()
            val correo = etCorreo.text.toString()
            val clave = etClave.text.toString()

            if (correo.isNotEmpty() && clave.isNotEmpty() && nombre.isNotEmpty()) {
                FirebaseAuth.getInstance()
                    .createUserWithEmailAndPassword(correo, clave)
                    .addOnCompleteListener { tarea ->
                        if (tarea.isSuccessful) {

                            guardarEnBaseDeDatos(nombre, correo)
                        } else {
                            mostrarAlerta("Error", "No se pudo registrar: ${tarea.exception?.message}")
                        }
                    }
            } else {
                mostrarAlerta("Atención", "Completa todos los campos")
            }
        }

        btnVolver.setOnClickListener { finish() }
    }

    private fun guardarEnBaseDeDatos(nombre: String, correo: String) {
        val db = FirebaseFirestore.getInstance()


        val datosUsuario = hashMapOf(
            "nombre" to nombre,
            "correo" to correo
        )

        //utilizar correo como id de usuario
        db.collection("usuarios").document(correo)
            .set(datosUsuario)
            .addOnSuccessListener {
                Toast.makeText(this, "Cuenta creada exitosamente", Toast.LENGTH_SHORT).show()
                //volver a login
                startActivity(Intent(this, LoginActivity::class.java))
                finish()
            }
            .addOnFailureListener {
                mostrarAlerta("Error", "Se creó la cuenta pero falló la base de datos")
            }
    }

    private fun mostrarAlerta(titulo: String, mensaje: String) {
        AlertDialog.Builder(this)
            .setTitle(titulo)
            .setMessage(mensaje)
            .setPositiveButton("OK", null)
            .show()
    }
}