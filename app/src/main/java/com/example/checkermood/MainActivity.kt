package com.example.checkermood

import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    private lateinit var etNama: EditText
    private lateinit var rgP1: RadioGroup
    private lateinit var rgP2: RadioGroup
    private lateinit var rgP3: RadioGroup
    private lateinit var btnCek: Button
    private lateinit var tvHasil: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        etNama = findViewById(R.id.etNama)
        rgP1 = findViewById(R.id.rgP1)
        rgP2 = findViewById(R.id.rgP2)
        rgP3 = findViewById(R.id.rgP3)
        btnCek = findViewById(R.id.btnCek)
        tvHasil = findViewById(R.id.tvHasil)

        btnCek.setOnClickListener {
            analyzePsychologicalMood()
        }
    }
    private fun analyzePsychologicalMood() {
        val nama = etNama.text.toString().trim()

        if (nama.isEmpty()) {
            etNama.error = "Nama tidak boleh kosong"
            Toast.makeText(this, "Tolong masukkan nama kamu", Toast.LENGTH_SHORT).show()
            return
        }

        if (rgP1.checkedRadioButtonId == -1 ||
            rgP2.checkedRadioButtonId == -1 ||
            rgP3.checkedRadioButtonId == -1) {
            Toast.makeText(this, "Jawab semua pertanyaan untuk hasil akurat!", Toast.LENGTH_SHORT).show()
            return
        }

        var score = 0
        if (rgP1.checkedRadioButtonId == R.id.rbP1Baik) score += 2
        if (rgP2.checkedRadioButtonId == R.id.rbP2Baik) score += 2
        if (rgP3.checkedRadioButtonId == R.id.rbP3Baik) score += 2

        val kesimpulan = when {
            score >= 5 -> "Luar biasa, $nama! Kamu memiliki 'Mental Resilience' yang sangat kuat hari ini. Terus sebarkan energi positif! ✨💪"
            score in 3..4 -> "Mood kamu cukup stabil, $nama. Kamu mampu mengelola emosi dengan baik meskipun ada tantangan. 😊☕"
            score in 1..2 -> "Kamu sedang di fase reflektif, $nama. Tarik napas dalam-dalam, jangan terlalu keras pada dirimu sendiri. 🧘🤍"
            else -> "Sepertinya hari ini cukup berat secara emosional, $nama. Ingatlah bahwa 'it's okay not to be okay'. Istirahatlah. ❤️😴"
        }

        tvHasil.text = kesimpulan
    }
}