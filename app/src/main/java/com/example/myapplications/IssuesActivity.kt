package com.example.myapplications

import android.net.Uri
import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class IssuesActivity : AppCompatActivity() {
    private val datos = mutableListOf<Issue>()
    private lateinit var adaptador: IssueAdapter
    private lateinit var id: String

    override fun onCreate(b: Bundle?) {
        super.onCreate(b)
        id = intent.getStringExtra("journal_id").orEmpty()
        if (id.isBlank()) {
            finish()
            return
        }

        val tituloRevista = intent.getStringExtra("titulo").orEmpty().ifBlank { "Revista UTEQ" }
        val sigla = intent.getStringExtra("sigla").orEmpty()
        val portada = intent.getStringExtra("portada").orEmpty()

        adaptador = IssueAdapter(datos, tituloRevista)
        configurarLista(
            titulo = tituloRevista,
            adaptador = adaptador,
            regresarTexto = "Regresar a Revistas",
            subtitulo = if (sigla.isNotBlank()) "$sigla · EDICIONES PUBLICADAS" else "EDICIONES PUBLICADAS",
            portadaUrl = portada
        ) { cargar() }

        cargar()
    }

    private fun cargar() {
        val estado = findViewById<TextView>(R.id.estado)
        estado.text = "Cargando ediciones..."
        Api.cancelar(this, this)
        Api.get(this, this, "issues.php?j_id=${Uri.encode(id)}", { arr ->
            datos.clear()
            for (i in 0 until arr.length()) {
                arr.optJSONObject(i)?.let { datos.add(Issue.desde(it)) }
            }
            adaptador.notifyDataSetChanged()
            estado.text = if (datos.isEmpty()) {
                "Sin ediciones · Reintentar"
            } else {
                "${datos.size} ediciones encontradas · Tocar para actualizar"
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