package com.example.myapplications

import android.content.Intent
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide

class IssueAdapter(
    private val datos: List<Issue>,
    private val nombreRevista: String
) : RecyclerView.Adapter<IssueAdapter.Holder>() {

    class Holder(p: View) : RecyclerView.ViewHolder(p) {
        val titulo: TextView = p.findViewById(R.id.titulo)
        val meta: TextView = p.findViewById(R.id.meta)
        val fecha: TextView = p.findViewById(R.id.fecha)
        val doi: TextView = p.findViewById(R.id.doi)
        val portada: ImageView = p.findViewById(R.id.portada)
    }

    override fun onCreateViewHolder(p: ViewGroup, t: Int) = Holder(
        LayoutInflater.from(p.context).inflate(R.layout.item_issue, p, false)
    )

    override fun getItemCount() = datos.size

    override fun onBindViewHolder(h: Holder, pos: Int) {
        val x = datos[pos]
        val tituloMostrar = x.titulo.ifBlank { nombreRevista }
        val metaTexto = "Vol. ${x.volumen} · Núm. ${x.numero} (${x.anio})"

        h.titulo.text = tituloMostrar
        h.meta.text = metaTexto
        h.fecha.text = "Publicado el: ${x.fecha}"
        h.doi.text = "DOI: ${x.doi}"

        Glide.with(h.portada).load(x.portada)
            .placeholder(android.R.drawable.ic_menu_gallery)
            .error(android.R.drawable.ic_menu_gallery)
            .into(h.portada)

        h.itemView.setOnClickListener {
            val i = Intent(it.context, PubsActivity::class.java)
            i.putExtra("issue_id", x.id)
            i.putExtra("titulo", tituloMostrar)
            i.putExtra("meta", metaTexto)
            i.putExtra("portada", x.portada)
            it.context.startActivity(i)
        }
    }
}