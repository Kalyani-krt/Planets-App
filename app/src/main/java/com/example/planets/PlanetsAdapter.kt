package com.example.planets

import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.planets.PlanetsAdapter.planetViewHolder

class PlanetsAdapter(context:Context,var planets: List<Planets>) : RecyclerView.Adapter<planetViewHolder>(){
    class planetViewHolder(itemView: View): RecyclerView.ViewHolder(itemView){
        var planetimage=itemView.findViewById<ImageView>(R.id.planet_imageView)
        var planetName=itemView.findViewById<TextView>(R.id.planetName)
        var planetMoon=itemView.findViewById<TextView>(R.id.planetMoon)

    }

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): planetViewHolder {
        var view= LayoutInflater.from(parent.context).inflate(R.layout.planetlist_item,parent,false)
        return planetViewHolder(view)
    }

    override fun onBindViewHolder(
        holder: planetViewHolder,
        position: Int
    ) {
    var planet=planets[position]
        holder.planetName.setText(planet.name)
        holder.planetMoon.setText(planet.moon)
        holder.planetimage.setImageResource(planet.img)
    }
    override fun getItemCount(): Int =planets.size


}