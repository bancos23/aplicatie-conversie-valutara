package com.example.curs_valutar.ui

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.curs_valutar.databinding.ItemRateBinding

class RatesAdapter : RecyclerView.Adapter<RatesAdapter.VH>() {
    private val items = mutableListOf<RateItem>()

    fun submit(list: List<RateItem>) {
        items.clear()
        items.addAll(list)
        notifyDataSetChanged()
    }

    class VH(val b: ItemRateBinding) : RecyclerView.ViewHolder(b.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): VH {
        val b = ItemRateBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return VH(b)
    }

    override fun onBindViewHolder(holder: VH, position: Int) {
        val item = items[position]
        holder.b.tvSymbol.text = item.symbol
        holder.b.tvValue.text = String.format("%.4f", item.value)
    }

    override fun getItemCount() = items.size
}