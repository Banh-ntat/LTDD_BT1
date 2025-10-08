package com.example.baitap

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.*

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val edtHoTen = findViewById<EditText>(R.id.edtHoTen)
        val edtTuoi = findViewById<EditText>(R.id.edtTuoi)
        val btnKiemTra = findViewById<Button>(R.id.btnKiemTra)
        val tvKetQua = findViewById<TextView>(R.id.tvKetQua)

        btnKiemTra.setOnClickListener {
            val ten = edtHoTen.text.toString().trim()
            val tuoi = edtTuoi.text.toString().toIntOrNull()

            if (ten.isEmpty() || tuoi == null) {
                tvKetQua.text = "Vui lòng nhập đầy đủ họ tên và tuổi!"
            } else {
                val loaiNguoi = when {
                    tuoi > 65 -> "Người già"
                    tuoi in 6..65 -> "Người lớn"
                    tuoi in 2..5 -> "Trẻ em"
                    else -> "Em bé"
                }
                tvKetQua.text = "$ten là $loaiNguoi."
            }
        }
    }
}
