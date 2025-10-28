package com.example.foodapp

import android.os.Bundle
import android.content.Intent
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.foodapp.databinding.ActivityScreen4Binding

class Screen4Activity : AppCompatActivity() {

    private lateinit var binding: ActivityScreen4Binding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Inisialisasi View Binding
        binding = ActivityScreen4Binding.inflate(layoutInflater)
        setContentView(binding.root)

        // Logika saat tombol Buat Akun diklik
        binding.btnCreateAccount.setOnClickListener {
            val fullName = binding.etFullName.text.toString().trim()
            val email = binding.etEmail.text.toString().trim()
            val username = binding.etUsernameRegister.text.toString().trim()
            val password = binding.etPasswordRegister.text.toString().trim()

            // Cek apakah semua field terisi
            if (fullName.isNotEmpty() && email.isNotEmpty() && username.isNotEmpty() && password.isNotEmpty()) {
                // Simulasi pendaftaran sukses
                Toast.makeText(this, "Akun $username berhasil dibuat!", Toast.LENGTH_LONG).show()

                // Navigasi ke Screen 5 (Dashboard/Home)
                val intent = Intent(this, Screen5Activity::class.java)
                intent.putExtra("NAMA_PENGGUNA", username) // Kirim data username
                startActivity(intent)
                finish() // Tutup layar register
            } else {
                // Tampilkan pesan error jika ada field kosong
                Toast.makeText(this, "Semua data harus diisi untuk mendaftar!", Toast.LENGTH_SHORT).show()
            }
        }

        // Logika saat teks "Login di sini" diklik (Kembali ke Screen 3)
        binding.tvBackToLogin.setOnClickListener {
            // Kembali ke halaman Login (Screen 3)
            val intent = Intent(this, Screen3Activity::class.java)
            startActivity(intent)
            finish() // Tutup layar register
        }
    }
}