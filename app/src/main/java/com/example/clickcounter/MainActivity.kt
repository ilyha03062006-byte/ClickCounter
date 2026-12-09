// Обновление проекта для ПР №8
package com.example.clickcounter

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    private var clickCount = 0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val tvCounter = findViewById<TextView>(R.id.tvCounter)
        val etCounterName = findViewById<EditText>(R.id.etCounterName)
        val btnAction = findViewById<Button>(R.id.btnAction)
        val btnReset = findViewById<Button>(R.id.btnReset)

        btnAction.setOnClickListener {
            clickCount++
            tvCounter.text = clickCount.toString()
        }

        btnReset.setOnClickListener {
            clickCount = 0
            tvCounter.text = "0"
            val name = etCounterName.text.toString().ifEmpty { "Счётчик" }
            Toast.makeText(this, "$name сброшен", Toast.LENGTH_SHORT).show()
        }
    }
}