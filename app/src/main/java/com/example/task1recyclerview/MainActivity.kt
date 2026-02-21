package com.example.task1recyclerview

import android.os.Bundle
import android.widget.LinearLayout
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.databinding.DataBindingUtil
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.task1recyclerview.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val binding: ActivityMainBinding = DataBindingUtil.setContentView(this, R.layout.activity_main)

val numbers = listOf<Myitem>(
        Myitem(R.drawable.number_one,"one","واحد"),
        Myitem(R.drawable.number_two, "Two", "اثنان"),
        Myitem(R.drawable.number_three, "Three", "ثلاثة"),
        Myitem(R.drawable.number_four, "Four", "أربعة"),
        Myitem(R.drawable.number_five, "Five", "خمسة"),
        Myitem(R.drawable.number_six, "Six", "ستة"),
        Myitem(R.drawable.number_seven, "Seven", "سبعة"),
        Myitem(R.drawable.number_eight, "Eight", "ثمانية"),
        Myitem(R.drawable.number_nine, "Nine", "تسعة"),
        Myitem(R.drawable.number_ten, "Ten", "عشرة")
)
       binding.rv.layoutManager= LinearLayoutManager(this)
       binding.rv.adapter= customAdapter(numbers)


    }
}
