package com.example.groupstagesimulator.simulation

import android.graphics.Color
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.groupstagesimulator.R
import com.example.groupstagesimulator.data.TeamStats

class StandingsAdapter(private var table: List<TeamStats>) : RecyclerView.Adapter<StandingsAdapter.StandingViewHolder>() {

    class StandingViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val indicatorDot: View = itemView.findViewById(R.id.indicator_dot)
        val position: TextView = itemView.findViewById(R.id.position)
        val teamName: TextView = itemView.findViewById(R.id.team_name)
        val played: TextView = itemView.findViewById(R.id.played)
        val wins: TextView = itemView.findViewById(R.id.wins)
        val draws: TextView = itemView.findViewById(R.id.draws)
        val losses: TextView = itemView.findViewById(R.id.losses)
        val goalDifference: TextView = itemView.findViewById(R.id.goal_difference)
        val points: TextView = itemView.findViewById(R.id.points)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): StandingViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_standing_row, parent, false)
        return StandingViewHolder(view)
    }

    override fun onBindViewHolder(holder: StandingViewHolder, position: Int) {
        val stats = table[position]

        holder.position.text = (position + 1).toString()
        holder.teamName.text = stats.team.name
        holder.played.text = stats.played.toString()
        holder.wins.text = stats.wins.toString()
        holder.draws.text = stats.draws.toString()
        holder.losses.text = stats.losses.toString()
        holder.goalDifference.text = stats.goalDifference.toString()
        holder.points.text = stats.points.toString()

        val indicatorColor = if (position < 2) {
            Color.parseColor( "#00D1FF")
        } else {
            Color.parseColor( "#FF9E0D")
        }
        holder.indicatorDot.background.setTint(indicatorColor)

    }

    override fun getItemCount(): Int = table.size
}