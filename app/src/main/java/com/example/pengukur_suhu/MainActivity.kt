package com.example.pengukur_suhu

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import java.text.DecimalFormat

class MainActivity : AppCompatActivity() {

    private lateinit var etCelsius: EditText
    private lateinit var btnConvert: Button
    private lateinit var tvResult: TextView

    private val formatter = DecimalFormat("#,##0.##") // maks 2 desimal

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val bars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(bars.left, bars.top, bars.right, bars.bottom)
            insets
        }

        etCelsius = findViewById(R.id.etCelsius)
        btnConvert = findViewById(R.id.btnConvert)
        tvResult = findViewById(R.id.tvResult)

        btnConvert.setOnClickListener {
            val raw = etCelsius.text.toString().trim()

            if (raw.isEmpty()) {
                etCelsius.error = "Masukkan suhu dalam °C"
                tvResult.text = "— °F"
                return@setOnClickListener
            }

            val celsius = raw.replace(',', '.').toDoubleOrNull()
            if (celsius == null) {
                etCelsius.error = "Angka tidak valid. Contoh: 3.5 atau -2"
                tvResult.text = "— °F"
                Toast.makeText(this, "Input tidak valid", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val fahrenheit = celsius * 9.0 / 5.0 + 32.0
            tvResult.text = "${formatter.format(fahrenheit)} °F"
            etCelsius.error = null
        }
    }
}
