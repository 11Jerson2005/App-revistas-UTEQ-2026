package com.example.myapplications

import android.net.Uri
import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class PubsActivity : AppCompatActivity() {
    private val datos = mutableListOf<Publicacion>()
    private val adaptador = PublicacionAdapter(datos)
    private lateinit var id: String

    override fun onCreate(b: Bundle?) {
        super.onCreate(b)
        id = intent.getStringExtra("issue_id").orEmpty()
        if (id.isBlank()) {
            finish()
            return
        }

        val tituloEdicion = intent.getStringExtra("titulo").orEmpty().ifBlank { "Edición UTEQ" }
        val meta = intent.getStringExtra("meta").orEmpty().ifBlank { "ARTÍCULOS CIENTÍFICOS" }
        val portada = intent.getStringExtra("portada").orEmpty()

        configurarLista(
            titulo = tituloEdicion,
            adaptador = adaptador,
            regresarTexto = "Regresar a Ediciones",
            subtitulo = meta,
            portadaUrl = portada
        ) { cargar() }

        cargar()
    }

    private fun cargar() {
        val estado = findViewById<TextView>(R.id.estado)
        estado.text = "Cargando artículos..."
        Api.cancelar(this, this)
        Api.get(this, this, "pubs.php?i_id=${Uri.encode(id)}", { arr ->
            datos.clear()
            for (i in 0 until arr.length()) {
                arr.optJSONObject(i)?.let { datos.add(Publicacion.desde(it)) }
            }
            adaptador.notifyDataSetChanged()
            estado.text = if (datos.isEmpty()) {
                "Sin artículos · Reintentar"
            } else {
                "${datos.size} artículos científicos · Tocar para actualizar"
            }
        }, {
            estado.text = "$it · Tocar para reintentar"
        })
    }

    override fun onDestroy() {
        Api.cancelar(this, this)
        super.onDestroy()
    }
}