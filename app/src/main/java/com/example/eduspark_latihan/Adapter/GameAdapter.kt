package com.example.eduspark_latihan.Adapter

import android.service.autofill.OnClickAction
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.eduspark_latihan.Model.Games
import com.example.eduspark_latihan.R
import org.w3c.dom.Text

class GameAdapter (private val games: List<Games>, private val onClick: (Games) -> Unit): RecyclerView.Adapter<GameAdapter.GamesViewholder>() {
    class GamesViewholder(view: View): RecyclerView.ViewHolder(view) {
        val name: TextView = view.findViewById<TextView>(R.id.GameName)
        val category: TextView = view.findViewById<TextView>(R.id.category)
        val players: TextView = view.findViewById<TextView>(R.id.players)

    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): GamesViewholder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.card_games, parent, false)
        return GamesViewholder(view)
    }

    override fun getItemCount(): Int = games.size

    override fun onBindViewHolder(holder: GamesViewholder, position: Int) {
        val game = games[position]
        holder.name.text = game.Name
        holder.category.text = game.CategoryId
        holder.players.text = "${game.TotalPlayers} players"

        holder.itemView.setOnClickListener { onClick(game) }
    }

}