package com.donbosco.uts_mobile

import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity

class WisataActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_wisata)

        val btnKembali = findViewById<Button>(R.id.btn_kembali)
        btnKembali.setOnClickListener {
            // Menutup halaman ini dan kembali ke MakananActivity sesuai soal nomor 3
            finish()
        }
    }
}