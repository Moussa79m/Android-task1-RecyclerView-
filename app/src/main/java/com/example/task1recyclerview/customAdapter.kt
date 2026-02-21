package com.example.task1recyclerview

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.core.view.LayoutInflaterCompat
import androidx.databinding.DataBindingUtil
import androidx.recyclerview.widget.RecyclerView
import com.example.task1recyclerview.databinding.ActivityMainBinding

class customAdapter(private val data :List<Myitem> ): RecyclerView.Adapter<customAdapter.MyViewHolder>() {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): MyViewHolder {
     val layout= LayoutInflater.from(parent.context).inflate(R.layout.custumcard,parent,false)
    return MyViewHolder(layout)
    }

    override fun onBindViewHolder(holder: MyViewHolder, position: Int) {
        val currentItem = data[position]
     holder.imageViewNumber.setImageResource(currentItem.image)
        holder.textViewEnglish.text = currentItem.englishText
        holder.textViewArabic.text  = currentItem.arabicText
    }

    override fun getItemCount(): Int {
   return data.size
    }


    class MyViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val imageViewNumber: ImageView = itemView.findViewById(R.id.iv)
        val textViewEnglish: TextView = itemView.findViewById(R.id.englishText)
        val textViewArabic: TextView = itemView.findViewById(R.id.arabicText)
    }


}