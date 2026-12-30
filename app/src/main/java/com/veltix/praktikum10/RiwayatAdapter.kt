
package com.veltix.praktikum10

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class RiwayatAdapter(
    private var aktivitasList: List<Aktivitas> = emptyList()
) : RecyclerView.Adapter<RiwayatAdapter.AktivitasViewHolder>() {

    class AktivitasViewHolder(itemView: View) :
        RecyclerView.ViewHolder(itemView) {

        val tvAction: TextView = itemView.findViewById(R.id.tvAction)
        val tvFilmTitle: TextView = itemView.findViewById(R.id.tvFilmTitle)
        val tvCreatedAt: TextView = itemView.findViewById(R.id.tvCreatedAt)
    }

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): AktivitasViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_aktivitas, parent, false)

        return AktivitasViewHolder(view)
    }

    override fun onBindViewHolder(
        holder: AktivitasViewHolder,
        position: Int
    ) {
        val aktivitas = aktivitasList[position]

        holder.tvAction.text = aktivitas.action

        holder.tvFilmTitle.text =
            aktivitas.filmTitle
                ?: aktivitas.query
                        ?: "Tidak ada informasi film"

        holder.tvCreatedAt.text = aktivitas.createdAt
    }

    override fun getItemCount(): Int {
        return aktivitasList.size
    }

    fun updateData(newList: List<Aktivitas>) {
        aktivitasList = newList
        notifyDataSetChanged()
    }
}
