package com.example.groupstagesimulator.simulation

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.groupstagesimulator.R
import com.example.groupstagesimulator.data.Match

class MatchesCarouselAdapter(private val matches: List<Match>) : RecyclerView.Adapter<MatchesCarouselAdapter.MatchViewHolder>() {

    class MatchViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val status: TextView = itemView.findViewById(R.id.status)
        val homeTeamName: TextView = itemView.findViewById(R.id.home_team_name)
        val awayTeamName: TextView = itemView.findViewById(R.id.away_team_name)
        val score: TextView = itemView.findViewById(R.id.score)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): MatchViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_match_card, parent, false)
        return MatchViewHolder(view)
    }

    override fun onBindViewHolder(holder: MatchViewHolder, position: Int) {
        val match = matches[position]
        holder.homeTeamName.text = match.homeTeam.name
        holder.awayTeamName.text = match.awayTeam.name
        holder.score.text = "${match.homeScore ?: 'X'} - ${match.awayScore ?: 'X'}"

        val roundNumber = (position / 2) + 1

        holder.status.text = "Full-Time • Round $roundNumber"
    }

    override fun getItemCount(): Int = matches.size
}