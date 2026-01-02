package com.projek.cafefinder

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide

class CafeAdapter(private val cafeList: List<Cafe>) : RecyclerView.Adapter<CafeAdapter.CafeViewHolder>() {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): CafeViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.item_cafe, parent, false)
        return CafeViewHolder(view)
    }

    override fun onBindViewHolder(holder: CafeViewHolder, position: Int) {
        val cafe = cafeList[position]
        holder.bind(cafe)
    }

    override fun getItemCount(): Int = cafeList.size

    inner class CafeViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        private val cafeImage: ImageView = itemView.findViewById(R.id.iv_cafe_image)
        private val cafeName: TextView = itemView.findViewById(R.id.tv_cafe_name)
        private val cafeAddress: TextView = itemView.findViewById(R.id.tv_cafe_address)

        fun bind(cafe: Cafe) {
            cafeName.text = cafe.name
            cafeAddress.text = cafe.address
            Glide.with(itemView.context)
                .load(cafe.imageUrl)
                .placeholder(R.drawable.logo)
                .into(cafeImage)
        }
    }
}
