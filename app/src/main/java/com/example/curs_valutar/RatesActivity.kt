package com.example.curs_valutar

import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import kotlinx.coroutines.launch
import com.example.curs_valutar.databinding.ActivityRatesBinding
import com.example.curs_valutar.ui.RatesAdapter
import com.example.curs_valutar.network.ApiClient
import com.example.curs_valutar.ui.RateItem

class RatesActivity : AppCompatActivity() {

    private lateinit var b: ActivityRatesBinding
    private val adapter = RatesAdapter()
    private var base = "EUR"

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        b = ActivityRatesBinding.inflate(layoutInflater)
        setContentView(b.root)

        b.rvRates.layoutManager = LinearLayoutManager(this)
        b.rvRates.adapter = adapter

        b.swipeRefresh.setOnRefreshListener {
            loadRates()
        }
        loadRates()
    }

    private fun loadRates() {
        b.swipeRefresh.isRefreshing = true
        lifecycleScope.launch {
            try {
                val resp = ApiClient.api.latest(base)
                b.tvLastUpdate.text = "Ultima actualizare: ${resp.date} (moneda ${resp.base})"

                val list = resp.rates.entries
                    .sortedBy { it.key }
                    .map { RateItem(it.key, it.value) }

                adapter.submit(list)
            } catch (e: Exception) {
                Toast.makeText(this@RatesActivity, "Eroare API: ${e.message}", Toast.LENGTH_LONG).show()
            } finally {
                b.swipeRefresh.isRefreshing = false
            }
        }
    }

}