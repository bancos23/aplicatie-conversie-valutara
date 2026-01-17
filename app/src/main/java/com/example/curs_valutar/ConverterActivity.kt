package com.example.curs_valutar

import android.annotation.SuppressLint
import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import com.example.curs_valutar.databinding.ActivityConverterBinding
import com.example.curs_valutar.network.ApiClient
import kotlinx.coroutines.launch
import java.util.Locale

class ConverterActivity : AppCompatActivity() {
    private lateinit var b: ActivityConverterBinding
    private var currencies: List<String> = emptyList()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        b = ActivityConverterBinding.inflate(layoutInflater)
        setContentView(b.root)

        loadCurrencies()

        b.btnSwap.setOnClickListener { swapSelections() }
        b.tvResult.setOnClickListener { convert() }
        b.btnConvert.setOnClickListener { convert() }
    }

    private fun loadCurrencies() {
        lifecycleScope.launch {
            try {
                val resp = ApiClient.api.latest("USD")
                currencies = (resp.rates.keys + resp.base).distinct().sorted()

                val adapter = ArrayAdapter(
                    this@ConverterActivity,
                    android.R.layout.simple_spinner_dropdown_item,
                    currencies
                )

                b.spFrom.adapter = adapter
                b.spTo.adapter = adapter

                b.spFrom.setSelection(currencies.indexOf("EUR").coerceAtLeast(0))
                b.spTo.setSelection(currencies.indexOf("RON").coerceAtLeast(0))

            } catch (e: Exception) {
                Toast.makeText(this@ConverterActivity, "Eroare API: ${e.message}", Toast.LENGTH_LONG).show()
            }
        }
    }

    @SuppressLint("SetTextI18n")
    private fun convert() {
        val amountStr = b.etAmount.text?.toString()?.trim().orEmpty()
        val amount = amountStr.toDoubleOrNull()
        if (amount == null) {
            b.tvResult.text = (0).toString()
            return
        }
        b.tilAmount.error = null

        val from = b.spFrom.selectedItem as? String ?: return
        val to = b.spTo.selectedItem as? String ?: return

        if (from == to) {
            val pretty = String.format(Locale.US, "%.4f", amount)
                .trimEnd('0')
                .trimEnd('.')
            b.tvResult.text = "Rezultat: $pretty $to"
            return
        }

        lifecycleScope.launch {
            try {
                val resp = ApiClient.api.latest(from)

                val rate = resp.rates[to]
                if (rate == null) {
                    Toast.makeText(this@ConverterActivity, "Nu exista rata pentru $to", Toast.LENGTH_LONG).show()
                    return@launch
                }

                val converted = amount * rate
                val pretty = String.format(Locale.US, "%.4f", converted)
                    .trimEnd('0')
                    .trimEnd('.')

                b.tvResult.text = "Rezultat: $pretty $to"

            } catch (e: Exception) {
                Toast.makeText(this@ConverterActivity, "Eroare conversie: ${e.message}", Toast.LENGTH_LONG).show()
            }
        }
    }

    private fun swapSelections() {
        val fromPos = b.spFrom.selectedItemPosition
        val toPos = b.spTo.selectedItemPosition
        if (fromPos >= 0 && toPos >= 0) {
            b.spFrom.setSelection(toPos)
            b.spTo.setSelection(fromPos)
        }
    }
}