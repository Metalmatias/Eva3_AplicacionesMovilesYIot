package com.example.eva2_pedroleiva_aplicacionyiot

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide

// IMPORTANTE: El nombre aquí debe ser IGUAL al del archivo
class AdaptadorNoticiaActivity(
    private val listaNoticias: List<Noticia>,
    private val alHacerClic: (Noticia) -> Unit
) : RecyclerView.Adapter<AdaptadorNoticiaActivity.NoticiaViewHolder>() {

    class NoticiaViewHolder(vista: View) : RecyclerView.ViewHolder(vista) {
        val tvTitulo: TextView = vista.findViewById(R.id.tvItemTitulo)
        val tvAutor: TextView = vista.findViewById(R.id.tvItemAutor)
        val tvResumen: TextView = vista.findViewById(R.id.tvItemResumen)
        val ivImagen: ImageView = vista.findViewById(R.id.ivItemImagen)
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

        if (noticia.urlImagen.isNotEmpty()) {
            Glide.with(holder.itemView.context)
                .load(noticia.urlImagen)
                .centerCrop()
                .placeholder(android.R.drawable.ic_menu_gallery)
                .into(holder.ivImagen)
        } else {
            holder.ivImagen.setImageResource(android.R.drawable.ic_menu_gallery)
        }

        holder.itemView.setOnClickListener {
            alHacerClic(noticia)
        }
    }
}