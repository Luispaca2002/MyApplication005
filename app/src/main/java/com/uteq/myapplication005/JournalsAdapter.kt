package com.uteq.myapplication005

import android.text.Html
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide

class JournalsAdapter(
    private val journals: List<Journals>,
    private val onClick: (Journals) -> Unit
) : RecyclerView.Adapter<JournalsAdapter.JournalViewHolder>() {

    class JournalViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val imgPortada: ImageView = view.findViewById(R.id.imgPortada)
        val txtNombre: TextView = view.findViewById(R.id.txtNombreRevista)
        val txtDescripcion: TextView = view.findViewById(R.id.txtDescripcionRevista)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): JournalViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_revista, parent, false)
        return JournalViewHolder(view)
    }

    override fun onBindViewHolder(holder: JournalViewHolder, position: Int) {
        val journal = journals[position]
        holder.txtNombre.text = journal.name
        holder.txtDescripcion.text = Html.fromHtml(journal.description, Html.FROM_HTML_MODE_LEGACY)

        Glide.with(holder.itemView.context)
            .load(journal.portadas)
            .placeholder(android.R.drawable.ic_menu_report_image)
            .error(android.R.drawable.ic_menu_gallery)
            .into(holder.imgPortada)

        holder.itemView.setOnClickListener { onClick(journal) }
    }

    override fun getItemCount(): Int = journals.size
}