package com.example.recyclerviewexample

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.recyclerviewexample.adapter.CricketAdapter

class MainActivity : AppCompatActivity() {
    var data = mutableListOf<cricket>()


    lateinit var recyclerView: RecyclerView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        recyclerView = findViewById(R.id.recview)



        data.add(cricket(
            R.drawable.king_kohli,
            "Virat Kohli",
            "King Of Cricket"
        ))

        data.add(cricket(
            R.drawable.rohit_sharma,
            "Rohit Sharma",
            "Hitman"
        ))

        data.add(cricket(
            R.drawable.rcb,
            "RCB",
            "IPL Team"
        ))

        data.add(cricket(
            R.drawable.cricket_1,
            "Cricket",
            "Best Sport"
        ))
        data.add(cricket(
            image=R.drawable.king_kohli_extra,
            name="king kohli",
            title="chase master"
        ))

        data.add(cricket(
            image=R.drawable.king_cricket_shots,
            name="virat kohli",
            title="king"
        ))
        data.add(cricket(
            image=R.drawable.cricket_wallpaper,
            name="cricket pitch",
            title="cricket wallpaper"
        ))
        data.add(cricket(
            image=R.drawable.indian_cricket_team_wallpapers,
            name="Indian cricket team",
            title="indian team"
        ))
        data.add(cricket(
            image=R.drawable.virat_kohli_in_rcb_colours,
            name="kohli",
            title="chase ace",
        ))


        recyclerView.layoutManager = LinearLayoutManager(this)

        recyclerView.adapter = CricketAdapter(data)

    }
}