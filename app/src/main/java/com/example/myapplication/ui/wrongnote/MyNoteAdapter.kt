package com.example.myapplication.ui.wrongnote

import android.graphics.Color
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.myapplication.R
import com.example.myapplication.data.model.Problem

class MyNoteAdapter(
    private val items: MutableList<Problem>,
    private val onDeleteClick: (Problem, Int) -> Unit
) : RecyclerView.Adapter<MyNoteAdapter.Holder>() {

    class Holder(view: View) : RecyclerView.ViewHolder(view) {
        val tvTitle: TextView = view.findViewById(R.id.tvWrongTitle)
        val tvSub: TextView = view.findViewById(R.id.tvWrongUserAnswer)
        val root: View = view // 아이템 전체 뷰
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): Holder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.wrong_note_item, parent, false)
        return Holder(view)
    }

    override fun onBindViewHolder(holder: Holder, position: Int) {
        val item = items[position]
        holder.tvTitle.text = item.question

        Log.d("dfdf","fdd")

        holder.tvSub.text = "정답: ${item.answer}"
        holder.tvSub.setTextColor(Color.parseColor("#333333"))

        holder.root.setOnLongClickListener {
            onDeleteClick(item, position)
            true // 이벤트 소비
        }
    }

    override fun getItemCount(): Int = items.size

    fun removeItem(position: Int) {
        if (position in items.indices) {
            items.removeAt(position)
            notifyItemRemoved(position)
            notifyItemRangeChanged(position, items.size)
        }
    }
}