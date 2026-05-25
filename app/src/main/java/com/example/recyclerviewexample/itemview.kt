package com.example.recyclerviewexample.adapter

import android.view.View
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.recyclerviewexample.R

class ItemView(itemView: View) : RecyclerView.ViewHolder(itemView) {

    lateinit var img : ImageView
    lateinit var name : TextView
    lateinit var title : TextView

    init {

        img = itemView.findViewById(R.id.img)
        name = itemView.findViewById(R.id.name)
        title = itemView.findViewById(R.id.title)

    }

}