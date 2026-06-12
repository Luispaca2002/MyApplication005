package com.uteq.myapplication005

import android.text.Html
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class PubsAdapter(
    private val pubs: List<Pubs>,
    private val onClick: (Pubs) -> Unit
) : RecyclerView.Adapter<PubsAdapter.PubViewHolder>() {

    class PubViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val txtTitle: TextView = view.findViewById(R.id.txtArticleTitle)
        val txtDoi: TextView = view.findViewById(R.id.txtArticleDoi)
        val txtAbstract: TextView = view.findViewById(R.id.txtArticleAbstract)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): PubViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_article, parent, false)
        return PubViewHolder(view)
    }

    override fun onBindViewHolder(holder: PubViewHolder, position: Int) {
        val pub = pubs[position]
        holder.txtTitle.text = pub.title
        holder.txtDoi.text = "DOI: ${pub.doi}"
        holder.txtAbstract.text = Html.fromHtml(pub.abstract, Html.FROM_HTML_MODE_LEGACY)

        holder.itemView.setOnClickListener { onClick(pub) }
    }

    override fun getItemCount(): Int = pubs.size
}