package com.example.foodapp

import android.os.Bundle
import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import com.example.foodapp.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Inisialisasi View Binding
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Logika saat tombol Start Now diklik
        binding.btnStartNow.setOnClickListener {
            // Navigasi ke Screen 2
            val intent = Intent(this, Screen2Activity::class.java)
            startActivity(intent)
            // Optional: Jika ini adalah splash screen, Anda bisa menutup MainActivity
            // finish()
        }
    }
}