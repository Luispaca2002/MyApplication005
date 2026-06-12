package com.uteq.myapplication005

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide

class IssuesAdapter(
    private val issues: List<Issues>,
    private val onClick: (Issues) -> Unit
) : RecyclerView.Adapter<IssuesAdapter.IssueViewHolder>() {

    class IssueViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val imgCover: ImageView = view.findViewById(R.id.imgVolumeCover)
        val txtTitle: TextView = view.findViewById(R.id.txtVolumeTitle)
        val txtDetails: TextView = view.findViewById(R.id.txtVolumeDetails)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): IssueViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_volume, parent, false)
        return IssueViewHolder(view)
    }

    override fun onBindViewHolder(holder: IssueViewHolder, position: Int) {
        val issue = issues[position]
        holder.txtTitle.text = issue.title
        holder.txtDetails.text = "Vol. ${issue.volume} No. ${issue.number} (${issue.year})"

        Glide.with(holder.itemView.context)
            .load(issue.cover)
            .placeholder(android.R.drawable.ic_menu_report_image)
            .error(android.R.drawable.ic_menu_gallery)
            .into(holder.imgCover)

        holder.itemView.setOnClickListener { onClick(issue) }
    }

    override fun getItemCount(): Int = issues.size
}