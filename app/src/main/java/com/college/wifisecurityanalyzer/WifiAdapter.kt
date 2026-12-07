package com.college.wifisecurityanalyzer

import android.content.Context
import android.net.wifi.ScanResult
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class WifiAdapter(
    private val context: Context,
    private val wifiList: List<ScanResult>,
    private val onItemClick: (ScanResult) -> Unit
) : RecyclerView.Adapter<WifiAdapter.WifiViewHolder>() {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): WifiViewHolder {
        val view = LayoutInflater.from(context)
            .inflate(R.layout.item_wifi, parent, false)
        return WifiViewHolder(view)
    }

    override fun onBindViewHolder(holder: WifiViewHolder, position: Int) {
        val result = wifiList[position]
        holder.ssid.text = result.SSID
        holder.signal.text = "Signal: ${result.level} dBm"
        holder.security.text = result.capabilities
        holder.itemView.setOnClickListener { onItemClick(result) }
    }

    override fun getItemCount(): Int = wifiList.size

    inner class WifiViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val ssid: TextView = itemView.findViewById(R.id.tvSsid)
        val signal: TextView = itemView.findViewById(R.id.tvSignal)
        val security: TextView = itemView.findViewById(R.id.tvSecurity)
    }
}
