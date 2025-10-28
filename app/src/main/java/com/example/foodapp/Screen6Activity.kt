package com.example.foodapp

import android.os.Bundle
import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import com.example.foodapp.databinding.ActivityScreen6Binding

class Screen6Activity : AppCompatActivity() {

    private lateinit var binding: ActivityScreen6Binding
    private val defaultUserName = "Nazwa"

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityScreen6Binding.inflate(layoutInflater)
        setContentView(binding.root)

        // Ambil data user dari intent (diasumsikan dari Screen 5)
        val userName = intent.getStringExtra("NAMA_PENGGUNA") ?: defaultUserName
        binding.tvGreeting6.text = "Halo, $userName!"

        // Logika Tombol Kirim (Menuju Screen 7)
        binding.btnNext.setOnClickListener {
            val intent = Intent(this, Screen7Activity::class.java)
            // Anda dapat mengirimkan data pesanan yang perlu diproses di Screen 7
            startActivity(intent)
        }

        // Setup Bottom Navigation Bar
        setupBottomNav()
    }

    private fun setupBottomNav() {
        // Set item 'Order' sebagai item yang terpilih
        binding.bottomNavigationView.selectedItemId = R.id.nav_order

        binding.bottomNavigationView.setOnItemSelectedListener { item ->
            when (item.itemId) {
                R.id.nav_home -> {
                    // Kembali ke Dashboard (Screen 5)
                    startActivity(Intent(this, Screen5Activity::class.java))
                    finish()
                    true
                }
                R.id.nav_order -> {
                    // Sudah di Screen 6
                    true
                }
                R.id.nav_profile -> {
                    // Navigasi ke Profile
                    // Untuk saat ini, bisa kembali ke Screen 5
                    // startActivity(Intent(this, Screen5Activity::class.java))
                    true
                }
                else -> false
            }
        }
    }
}