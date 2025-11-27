package com.example.myapplication

import android.os.Bundle
import android.view.LayoutInflater
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.myapplication.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding

    private lateinit var pref: Pref

    private var  counter:Int = 0
    
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)


        binding = ActivityMainBinding.inflate(layoutInflater)
        pref = Pref(this)
        enableEdgeToEdge()
        setContentView(binding.root)

        counter = pref.getCount()
        binding.tvCount.text = counter.toString()
        binding.btnPlus.setOnClickListener {
            counter++
            binding.tvCount.text = counter.toString()
            pref.saveCount(counter)
        }
        counter = pref.getCount()
        binding.tvCount.text = counter.toString()
        binding.btnMinus.setOnClickListener {
            counter--
            binding.tvCount.text = counter.toString()
            pref.saveCount(counter)
        }
    }

}