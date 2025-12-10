package com.example.myapplication.ui.wrongnote

import android.graphics.Color
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.myapplication.R
import com.example.myapplication.data.model.Problem

class FrequentWrongAdapter(
    private val items: List<Problem>
) : RecyclerView.Adapter<FrequentWrongAdapter.Holder>() {

    class Holder(view: View) : RecyclerView.ViewHolder(view) {
        val tvTitle: TextView = view.findViewById(R.id.tvWrongTitle)
        val tvSub: TextView = view.findViewById(R.id.tvWrongUserAnswer)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): Holder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.wrong_note_item, parent, false)
        return Holder(view)
    }

    override fun onBindViewHolder(holder: Holder, position: Int) {
        val item = items[position]

        holder.tvTitle.text = item.question

        val attempts = item.totalAttempts ?: 0
        holder.tvSub.text = "정답: ${item.answer}  |  총 ${attempts}회 도전"
        holder.tvSub.setTextColor(Color.parseColor("#555555"))
    }

    override fun getItemCount(): Int = items.size
}