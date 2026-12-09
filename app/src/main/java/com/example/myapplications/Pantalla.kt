package com.example.myapplications

import android.view.View
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide

fun AppCompatActivity.configurarLista(
    titulo: String,
    adaptador: RecyclerView.Adapter<*>,
    regresarTexto: String? = null,
    subtitulo: String? = null,
    portadaUrl: String? = null,
    recargar: () -> Unit
) {
    setContentView(R.layout.activity_lista)

    if (!regresarTexto.isNullOrBlank()) {
        findViewById<LinearLayout>(R.id.btnRegresar).apply {
            visibility = View.VISIBLE
            setOnClickListener { finish() }
        }
        findViewById<TextView>(R.id.txtRegresar).text = regresarTexto
    }

    if (subtitulo.isNullOrBlank()) {
        findViewById<LinearLayout>(R.id.cabeceraSimple).visibility = View.VISIBLE
        findViewById<LinearLayout>(R.id.cabeceraDetalle).visibility = View.GONE
        findViewById<TextView>(R.id.encabezado).text = titulo
    } else {
        findViewById<LinearLayout>(R.id.cabeceraSimple).visibility = View.GONE
        findViewById<LinearLayout>(R.id.cabeceraDetalle).visibility = View.VISIBLE
        findViewById<TextView>(R.id.tituloDetalle).text = titulo
        findViewById<TextView>(R.id.subtituloDetalle).text = subtitulo

        val img = findViewById<ImageView>(R.id.imgCabecera)
        Glide.with(img).load(portadaUrl)
            .placeholder(android.R.drawable.ic_menu_gallery)
            .error(android.R.drawable.ic_menu_gallery)
            .into(img)
    }

    findViewById<TextView>(R.id.estado).setOnClickListener { recargar() }

    findViewById<RecyclerView>(R.id.lista).apply {
        layoutManager = LinearLayoutManager(this@configurarLista)
        adapter = adaptador
    }

    ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.raiz)) { v, w ->
        val i = w.getInsets(WindowInsetsCompat.Type.systemBars())
        v.setPadding(i.left, i.top, i.right, i.bottom)
        w
    }
}