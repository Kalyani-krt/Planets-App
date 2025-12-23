package com.example.planets

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.planets.Planets

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        var rvPlanetsList=findViewById<RecyclerView>(R.id.rvPlanetsList)

        var planet1=listOf<Planets>(
            Planets("Mercury","0 Moons",R.drawable.mercury),
            Planets("Earth","0 Moons",R.drawable.earth),
            Planets("Jupiter","1 Moons",R.drawable.jupiter),
            Planets("Mars","2 Moons",R.drawable.mars),
            Planets("Neptune","79 Moons",R.drawable.neptune),
            Planets("Pluto","83 Moons",R.drawable.pluto),
            Planets("Saturn","5 Moons",R.drawable.saturn),
            Planets("Uranus","1 Moons",R.drawable.uranus),
            Planets("Venus","0 Moons",R.drawable.venus))

       var adapter= PlanetsAdapter(this,planet1)
        rvPlanetsList.layoutManager= LinearLayoutManager(this)
        rvPlanetsList.adapter=adapter
    }
}