package com.example.myapplication.ui.home

import android.app.Dialog
import android.content.Context
import android.graphics.Color
import android.graphics.drawable.ColorDrawable
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.myapplication.R
import com.example.myapplication.data.remote.RetrofitClient
import com.example.myapplication.util.CharacterManager
import com.google.android.material.button.MaterialButton
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

// 상점 아이템 데이터
data class ShopItem(val imageRes: Int, val price: Int, val index: Int, var isOwned: Boolean, var isSelected: Boolean)

class ShopDialog(
    private val context: Context,
    private val userId: Long,
    private val currentPoints: Int,
    private val ownedIndices: List<Int>,
    private val selectedIndex: Int,
    private val onCharacterChanged: (Int, Int) -> Unit // 콜백
) {
    private val dialog = Dialog(context)

    private val allCharacters = listOf(
        ShopItem(CharacterManager.getPreviewImage(0), 0, 0, false, false),

        ShopItem(CharacterManager.getPreviewImage(1), 1000, 1, false, false),

        ShopItem(CharacterManager.getPreviewImage(2), 2000, 2, false, false)
    )

    fun show() {
        dialog.setContentView(R.layout.dialog_shop)
        dialog.window?.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))

        allCharacters.forEach {
            it.isOwned = ownedIndices.contains(it.index)
            it.isSelected = (it.index == selectedIndex)
        }

        val rvShop = dialog.findViewById<RecyclerView>(R.id.rvShop)
        val tvMyPoints = dialog.findViewById<TextView>(R.id.tvShopPoints)
        val btnClose = dialog.findViewById<MaterialButton>(R.id.btnCloseShop)

        tvMyPoints.text = "보유 포인트: $currentPoints P"

        rvShop.layoutManager = GridLayoutManager(context, 2)
        rvShop.adapter = ShopAdapter(allCharacters, currentPoints)

        btnClose.setOnClickListener { dialog.dismiss() }
        dialog.show()
    }

    inner class ShopAdapter(val items: List<ShopItem>, var myPoints: Int) : RecyclerView.Adapter<ShopAdapter.Holder>() {

        inner class Holder(itemView: View) : RecyclerView.ViewHolder(itemView) {
            val img = itemView.findViewById<ImageView>(R.id.itemImage)
            val btnAction = itemView.findViewById<MaterialButton>(R.id.itemBtnAction)
            val tvPrice = itemView.findViewById<TextView>(R.id.itemPrice)

            fun bind(item: ShopItem) {
                img.setImageResource(item.imageRes)

                if (item.isSelected) {
                    btnAction.text = "장착중"
                    btnAction.isEnabled = false
                    btnAction.setBackgroundColor(Color.GRAY)
                    tvPrice.visibility = View.GONE // 가격 숨김
                }
                else if (item.isOwned) {
                    btnAction.text = "장착하기"
                    btnAction.isEnabled = true
                    btnAction.setBackgroundColor(Color.parseColor("#57419d"))
                    tvPrice.visibility = View.GONE

                    btnAction.setOnClickListener {
                        onCharacterChanged(item.index, myPoints)
                        dialog.dismiss()
                    }
                }
                else {
                    btnAction.text = "구매"

                    val canBuy = myPoints >= item.price
                    btnAction.isEnabled = canBuy
                    btnAction.setBackgroundColor(if (canBuy) Color.parseColor("#FF5252") else Color.LTGRAY)

                    tvPrice.visibility = View.VISIBLE
                    tvPrice.text = "${item.price} P"

                    btnAction.setOnClickListener {
                        buy(item)
                    }
                }
            }

            private fun buy(item: ShopItem) {
                CoroutineScope(Dispatchers.Main).launch {
                    try {
                        val response = withContext(Dispatchers.IO) {
                            RetrofitClient.problemApiService.buyCharacter(userId, item.index, item.price)
                        }

                        if (response.isSuccessful) {
                            val body = response.body()
                            val success = body?.get("success") as? Boolean ?: false

                            if (success) {
                                Toast.makeText(context, "구매 성공!", Toast.LENGTH_SHORT).show()
                                val newPoints = (body?.get("newPoints") as? Number)?.toInt() ?: 0

                                myPoints = newPoints
                                item.isOwned = true
                                notifyDataSetChanged()

                                dialog.findViewById<TextView>(R.id.tvShopPoints).text = "보유 포인트: $myPoints P"
                            } else {
                                val msg = body?.get("message") as? String ?: "구매 실패"

                                if (msg.contains("이미 보유")) {
                                    item.isOwned = true
                                    notifyDataSetChanged() // 버튼을 '장착하기'로 즉시 변경
                                    Toast.makeText(context, "이미 보유 중인 캐릭터입니다.", Toast.LENGTH_SHORT).show()
                                } else {
                                    Toast.makeText(context, msg, Toast.LENGTH_SHORT).show()
                                }
                            }
                        }
                    } catch (e: Exception) {
                        Toast.makeText(context, "네트워크 오류", Toast.LENGTH_SHORT).show()
                    }
                }
            }
        }

        override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): Holder {
            val view = LayoutInflater.from(context).inflate(R.layout.item_shop_character, parent, false)
            return Holder(view)
        }
        override fun getItemCount() = items.size
        override fun onBindViewHolder(holder: Holder, position: Int) = holder.bind(items[position])
    }
}