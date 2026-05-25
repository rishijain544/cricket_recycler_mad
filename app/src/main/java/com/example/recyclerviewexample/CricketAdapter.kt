package com.example.recyclerviewexample.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.recyclerviewexample.R
import com.example.recyclerviewexample.cricket

class CricketAdapter(var data:List<cricket>)
    : RecyclerView.Adapter<ItemView>() {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ItemView {

        var view = LayoutInflater.from(parent.context)
            .inflate(R.layout.items_layout,parent,false)

        return ItemView(view)

    }

    override fun getItemCount(): Int {

        return data.size
    }

    override fun onBindViewHolder(holder: ItemView, position: Int) {

        holder.img.setImageResource(data[position].image!!)
        holder.name.text = data[position].name
        holder.title.text = data[position].title

    }
}