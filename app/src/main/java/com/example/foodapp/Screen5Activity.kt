package com.example.foodapp

import android.os.Bundle
import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.foodapp.databinding.ActivityScreen5Binding

class Screen5Activity : AppCompatActivity() {

    private lateinit var binding: ActivityScreen5Binding
    private val defaultUserName = "Nazwa"

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityScreen5Binding.inflate(layoutInflater)
        setContentView(binding.root)

        // 1. Ambil Nama Pengguna dari Intent
        val receivedName = intent.getStringExtra("NAMA_PENGGUNA")
        val userName = receivedName ?: defaultUserName

        // Perbarui sapaan
        binding.tvGreeting.text = "Halo, $userName!"

        // 2. Setup RecyclerView (Menu Makanan)
        setupRecyclerView()

        // 3. Setup Bottom Navigation Bar
        setupBottomNav(userName)
    }

    private fun setupRecyclerView() {
        // Daftar 10+ Menu Makanan
        val foodList = listOf(
            FoodItem(1, "Nasi Goreng Spesial", "Nasi yang digoreng dengan rempah khas.", "Rp 25.000", R.drawable.foodapp),
            FoodItem(2, "Mie Ayam Bakso", "Mie kenyal dengan ayam cincang dan bakso.", "Rp 22.000", R.drawable.foodapp),
            FoodItem(3, "Sate Ayam Madura", "10 tusuk sate ayam dengan bumbu kacang.", "Rp 30.000", R.drawable.foodapp),
            FoodItem(4, "Gado-Gado Komplit", "Sayuran segar dengan bumbu kacang kental.", "Rp 18.000", R.drawable.foodapp),
            FoodItem(5, "Rendang Sapi", "Daging sapi dimasak santan dan rempah.", "Rp 35.000", R.drawable.foodapp),
            FoodItem(6, "Soto Betawi", "Soto kuah santan dengan daging sapi.", "Rp 28.000", R.drawable.foodapp),
            FoodItem(7, "Ayam Geprek Sambal Matah", "Ayam krispi dengan sambal matah pedas.", "Rp 20.000", R.drawable.foodapp),
            FoodItem(8, "Pecel Lele", "Ikan lele goreng dengan sambal terasi.", "Rp 17.000", R.drawable.foodapp),
            FoodItem(9, "Martabak Telur Mini", "Martabak gurih dengan daging cincang.", "Rp 15.000", R.drawable.foodapp),
            FoodItem(10, "Es Teh Manis Jumbo", "Minuman penyegar saat makan.", "Rp 5.000", R.drawable.foodapp),
            FoodItem(11, "Jus Alpukat", "Jus buah alpukat murni dan kental.", "Rp 12.000", R.drawable.foodapp)
        )

        binding.rvFoodMenu.apply {
            layoutManager = LinearLayoutManager(this@Screen5Activity)
            adapter = FoodAdapter(foodList)
        }
    }

    private fun setupBottomNav(userName: String) {
        binding.bottomNavigationView.setOnItemSelectedListener { item ->
            when (item.itemId) {
                R.id.nav_home -> {
                    // Sudah di Home (Screen 5), tidak perlu navigasi
                    true
                }
                R.id.nav_order -> {
                    // TODO: Navigasi ke Screen Order (Tidak ada di wireframe, bisa diarahkan ke Screen 6/7)
                    // Untuk saat ini, kita akan arahkan ke Screen 6 yang merupakan kelanjutan alur
                    startActivity(Intent(this, Screen6Activity::class.java))
                    true
                }
                R.id.nav_profile -> {
                    // Navigasi ke Screen 5 (yang juga menampilkan opsi profile di wireframe)
                    // Di implementasi nyata, ini akan menampilkan Profile Fragment
                    // Untuk saat ini, tidak ada aksi (tetap di screen 5)
                    true
                }
                else -> false
            }
        }
    }
}