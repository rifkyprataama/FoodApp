package com.example.foodapp

import android.os.Bundle
import android.content.Intent
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.foodapp.databinding.ActivityScreen3Binding

class Screen3Activity : AppCompatActivity() {

    private lateinit var binding: ActivityScreen3Binding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Inisialisasi View Binding
        binding = ActivityScreen3Binding.inflate(layoutInflater)
        setContentView(binding.root)

        // Logika saat tombol Login diklik
        binding.btnLoginUser.setOnClickListener {
            val username = binding.etUsernameLogin.text.toString().trim()
            val password = binding.etPasswordLogin.text.toString().trim()

            // Cek apakah field terisi
            if (username.isNotEmpty() && password.isNotEmpty()) {
                // Logika otentikasi sukses (simulasi)

                // Navigasi ke Screen 5 (Dashboard/Home)
                val intent = Intent(this, Screen5Activity::class.java)
                // Kirim data username ke screen berikutnya
                intent.putExtra("NAMA_PENGGUNA", username)
                startActivity(intent)
                finish() // Tutup layar login agar user tidak bisa kembali dengan tombol back
            } else {
                // Tampilkan pesan error jika field kosong
                Toast.makeText(this, "Username dan Password harus diisi!", Toast.LENGTH_SHORT).show()
            }
        }
    }
}