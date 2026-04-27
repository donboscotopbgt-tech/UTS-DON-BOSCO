package com.donbosco.uts_mobile

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity

class MakananActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_makanan)

        // Pastikan ID btn_ke_wisata sudah ada di activity_makanan.xml
        val btnKeWisata = findViewById<Button>(R.id.btn_ke_wisata)

        btnKeWisata.setOnClickListener {
            val intent = Intent(this, WisataActivity::class.java)
            startActivity(intent)
        }
    }
}