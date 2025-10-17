package com.example.coffeonline.Adapter

import android.content.Context
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.example.coffeonline.Model.SpecialModel
import com.example.coffeonline.databinding.ViewholderSpecialBinding

class SpecialAdaptaer(val items: MutableList<SpecialModel>): RecyclerView.Adapter<SpecialAdaptaer.SpecialViewHolder>() {

    lateinit var context: Context

    class SpecialViewHolder (val binding: ViewholderSpecialBinding): RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): SpecialAdaptaer.SpecialViewHolder {
        context = parent.context
        val binding = ViewholderSpecialBinding.inflate(
            android.view.LayoutInflater.from(parent.context), parent, false
        )
        return SpecialViewHolder(binding)
    }

    override fun onBindViewHolder(holder: SpecialAdaptaer.SpecialViewHolder, position: Int) {
        val item = items[position]
        holder.binding.specialtitile.text = item.title
        holder.binding.specialprice.text = "$${item.price}"
        holder.binding.ratingBar.rating = item.rating.toFloat()

        Glide.with(context).load(item.picUrl[0]).into(holder.binding.sepecialimg)

    }

    override fun getItemCount(): Int = items.size
}