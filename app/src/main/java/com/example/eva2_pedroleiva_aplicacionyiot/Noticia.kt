package com.example.eva2_pedroleiva_aplicacionyiot

//Modelo de datos de noticias
data class Noticia(
    var id: String = "",
    val titulo: String = "",
    val resumen: String = "",
    val contenido: String = "",
    val autor: String = "",
    val fecha: String = ""
)