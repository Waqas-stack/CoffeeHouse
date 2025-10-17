package com.example.coffeonline.Adapter

import android.R
import android.content.Context
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.example.coffeonline.Model.PopularModel
import com.example.coffeonline.databinding.ViewholderPopularBinding

class PopularAdapter(val items: MutableList<PopularModel>): RecyclerView.Adapter<PopularAdapter.PopularViewHolder>() {

    lateinit var context: Context

    class PopularViewHolder (val binding: ViewholderPopularBinding): RecyclerView.ViewHolder(binding.root)


    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): PopularAdapter.PopularViewHolder {
        context = parent.context
        val binding = ViewholderPopularBinding.inflate(
            android.view.LayoutInflater.from(parent.context), parent, false
        )
        return PopularViewHolder(binding)
    }

    override fun onBindViewHolder(holder: PopularViewHolder, position: Int) {
        val item = items[position]
        holder.binding.populartitile.text = item.title
        holder.binding.extratxt.text = item.extra
//        holder.binding.pricetxt.text = "$${item.price}"
        // You can load image using libraries like Glide or Picasso
        // Example with Glide:
        if (!item.picUrl.isNullOrEmpty()) {
            Glide.with(context).load(item.picUrl[0]).into(holder.binding.pic)
        } else {
            // Default placeholder image (optional)
            holder.binding.pic.setImageResource(R.drawable.btn_plus)
        }
    }

    override fun getItemCount(): Int = items.size
}