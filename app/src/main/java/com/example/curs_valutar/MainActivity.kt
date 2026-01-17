package com.example.curs_valutar

import android.content.Intent
import android.os.Bundle
import android.view.View
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        findViewById<View>(R.id.btnRates).setOnClickListener {
            startActivity(Intent(this, RatesActivity::class.java))
        }

        findViewById<View>(R.id.btnConvert).setOnClickListener {
            startActivity(Intent(this, ConverterActivity::class.java))
        }
    }
}