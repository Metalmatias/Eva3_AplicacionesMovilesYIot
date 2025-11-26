package com.example.eva2_pedroleiva_aplicacionyiot

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore

class LoginActivity : AppCompatActivity() {

    // Instancia de la base de datos para buscar la clave temporal
    private val db = FirebaseFirestore.getInstance()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_login)

        // Referencias
        val etCorreo = findViewById<EditText>(R.id.etCorreoLogin)
        val etClave = findViewById<EditText>(R.id.etClaveLogin)
        val btnIniciar = findViewById<Button>(R.id.btnIniciarSesion)
        val tvRecuperar = findViewById<TextView>(R.id.tvIrRecuperar)
        val tvRegistrar = findViewById<TextView>(R.id.tvIrRegistro)

        btnIniciar.setOnClickListener {
            val correo = etCorreo.text.toString()
            val clave = etClave.text.toString()

            if (correo.isNotEmpty() && clave.isNotEmpty()) {

                FirebaseAuth.getInstance()
                    .signInWithEmailAndPassword(correo, clave)
                    .addOnCompleteListener { tarea ->
                        if (tarea.isSuccessful) {
                            irAlHome()
                        } else {
                            validarClaveTemporal(correo, clave)
                        }
                    }
            } else {
                Toast.makeText(this, "Por favor ingresa correo y contraseña", Toast.LENGTH_SHORT).show()
            }
        }


        tvRecuperar.setOnClickListener {
            startActivity(Intent(this, RecuperarActivity::class.java))
        }

        tvRegistrar.setOnClickListener {
            startActivity(Intent(this, RegistroActivity::class.java))
        }
    }

    // Validacion clave temporal
    private fun validarClaveTemporal(correo: String, claveIngresada: String) {
        db.collection("usuarios").document(correo).get()
            .addOnSuccessListener { documento ->
                if (documento.exists()) {
                    // Sacar clave temporal del documento
                    val claveTemporal = documento.getString("clave_temporal")

                    if (claveTemporal != null && claveTemporal == claveIngresada) {
                        Toast.makeText(this, "Acceso concedido (Clave Temporal)", Toast.LENGTH_LONG).show()
                        irAlHome()
                    } else {
                        mostrarAlerta("Error de Acceso", "Contraseña incorrecta")
                    }
                } else {
                    mostrarAlerta("Error", "Usuario no encontrado")
                }
            }
            .addOnFailureListener {
                mostrarAlerta("Error", "Error de conexión")
            }
    }


    private fun irAlHome() {
        startActivity(Intent(this, HomeActivity::class.java))
        finish()
    }

    //Alertas simples
    private fun mostrarAlerta(titulo: String, mensaje: String) {
        AlertDialog.Builder(this)
            .setTitle(titulo)
            .setMessage(mensaje)
            .setPositiveButton("OK", null)
            .show()
    }
}