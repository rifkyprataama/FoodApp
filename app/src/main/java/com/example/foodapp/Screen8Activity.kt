package com.example.foodapp

import android.os.Bundle
import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import com.example.foodapp.databinding.ActivityScreen8Binding

class Screen8Activity : AppCompatActivity() {

    private lateinit var binding: ActivityScreen8Binding
    private val defaultUserName = "Nazwa"

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityScreen8Binding.inflate(layoutInflater)
        setContentView(binding.root)

        // Asumsi data user diterima dari Screen 7 atau disimpan secara global
        val userName = intent.getStringExtra("NAMA_PENGGUNA") ?: defaultUserName
        binding.tvGreeting8.text = "Halo, $userName,"

        // Logika saat tombol Selesai diklik (Kembali ke Dashboard/Home)
        binding.btnDone.setOnClickListener {
            // Navigasi ke Screen 5 (Dashboard/Home)
            val intent = Intent(this, Screen5Activity::class.java)
            // Hapus semua activity di belakang agar Screen 5 menjadi activity root
            intent.flags = Intent.FLAG_ACTIVITY_CLEAR_TOP or Intent.FLAG_ACTIVITY_NEW_TASK
            startActivity(intent)
            finish()
        }
    }
}