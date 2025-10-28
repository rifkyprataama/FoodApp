package com.example.foodapp

import android.os.Bundle
import android.content.Intent
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.foodapp.databinding.ActivityScreen7Binding

class Screen7Activity : AppCompatActivity() {

    private lateinit var binding: ActivityScreen7Binding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityScreen7Binding.inflate(layoutInflater)
        setContentView(binding.root)

        // Logika saat tombol Order dan Kirim diklik
        binding.btnOrderAndSend.setOnClickListener {
            val recipientName = binding.etRecipientName.text.toString().trim()
            val contactNumber = binding.etContactNumber.text.toString().trim()
            val fullAddress = binding.etFullAddress.text.toString().trim()

            // Cek validasi sederhana
            if (recipientName.isNotEmpty() && contactNumber.isNotEmpty() && fullAddress.isNotEmpty()) {

                Toast.makeText(this, "Alamat dikonfirmasi. Menuju Konfirmasi Akhir...", Toast.LENGTH_SHORT).show()

                // Navigasi ke Screen 8 (Terima Kasih/Konfirmasi Akhir)
                val intent = Intent(this, Screen8Activity::class.java)
                startActivity(intent)
                finish()

            } else {
                Toast.makeText(this, "Mohon lengkapi Nama, Kontak, dan Alamat Anda.", Toast.LENGTH_LONG).show()
            }
        }
    }
}