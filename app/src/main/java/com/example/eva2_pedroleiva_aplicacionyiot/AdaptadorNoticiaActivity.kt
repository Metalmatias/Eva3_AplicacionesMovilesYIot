package com.example.eva2_pedroleiva_aplicacionyiot

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class AdaptadorNoticiaActivity(
    private val listaNoticias: List<Noticia>,
    private val alHacerClic: (Noticia) -> Unit
) : RecyclerView.Adapter<AdaptadorNoticiaActivity.NoticiaViewHolder>() {

    class NoticiaViewHolder(vista: View) : RecyclerView.ViewHolder(vista) {
        val tvTitulo: TextView = vista.findViewById(R.id.tvItemTitulo)
        val tvAutor: TextView = vista.findViewById(R.id.tvItemAutor)
        val tvResumen: TextView = vista.findViewById(R.id.tvItemResumen)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): NoticiaViewHolder {
        val vista = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_noticia, parent, false)
        return NoticiaViewHolder(vista)
    }

    override fun getItemCount() = listaNoticias.size

    override fun onBindViewHolder(holder: NoticiaViewHolder, position: Int) {
        val noticia = listaNoticias[position]

        holder.tvTitulo.text = noticia.titulo
        holder.tvAutor.text = "Por: ${noticia.autor}"
        holder.tvResumen.text = noticia.resumen

        holder.itemView.setOnClickListener {
            alHacerClic(noticia)
        }
    }
}