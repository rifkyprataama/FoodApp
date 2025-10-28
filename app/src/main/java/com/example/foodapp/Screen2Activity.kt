package com.example.foodapp

import android.os.Bundle
import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import com.example.foodapp.databinding.ActivityScreen2Binding

class Screen2Activity : AppCompatActivity() {

    private lateinit var binding: ActivityScreen2Binding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Inisialisasi View Binding untuk activity_screen2.xml
        binding = ActivityScreen2Binding.inflate(layoutInflater)
        setContentView(binding.root)

        // Logika saat tombol Register diklik (Menuju Screen 4)
        binding.btnRegister.setOnClickListener {
            val intent = Intent(this, Screen4Activity::class.java)
            startActivity(intent)
        }

        // Logika saat tombol Login diklik (Menuju Screen 3)
        binding.btnLogin.setOnClickListener {
            val intent = Intent(this, Screen3Activity::class.java)
            startActivity(intent)
        }
    }
}