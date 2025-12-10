package com.example.myapplication.ui.stats

import android.content.Context
import android.widget.TextView
import com.example.myapplication.R
import com.github.mikephil.charting.components.MarkerView
import com.github.mikephil.charting.data.Entry
import com.github.mikephil.charting.highlight.Highlight
import com.github.mikephil.charting.utils.MPPointF

class CustomMarkerView(context: Context, layoutResource: Int, private val tooltipLabels: List<String>) : MarkerView(context, layoutResource) {

    private val tvContent: TextView = findViewById(R.id.tvContent)

    override fun refreshContent(e: Entry?, highlight: Highlight?) {
        if (e == null) return

        val index = e.x.toInt()
        val dateText = if (index >= 0 && index < tooltipLabels.size) tooltipLabels[index] else ""
        val value = e.y.toInt()

        tvContent.text = "$dateText : ${value}문제"

        super.refreshContent(e, highlight)
    }

    override fun getOffset(): MPPointF {
        return MPPointF(-(width / 2).toFloat(), -height.toFloat() - 20)
    }
}