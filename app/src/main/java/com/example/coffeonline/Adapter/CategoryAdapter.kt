package com.example.coffeonline.Adapter

import android.content.Context
import android.os.Handler
import android.os.Looper
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.RecyclerView
import com.example.coffeonline.Model.CategoryModel
import com.example.coffeonline.databinding.ViewholderCategoryBinding

class CategoryAdapter(val items: MutableList<CategoryModel>): RecyclerView.Adapter<CategoryAdapter.CategoryViewHolder>() {

    private lateinit var context: Context
    private var selectedPosition = -1
    private var lastselectedPosition = -1

    class CategoryViewHolder(val binding: ViewholderCategoryBinding) : RecyclerView.ViewHolder (binding.root)

    override fun onCreateViewHolder(parent: android.view.ViewGroup, viewType: Int): CategoryViewHolder {
        context = parent.context
        val binding = ViewholderCategoryBinding.inflate(
            android.view.LayoutInflater.from(parent.context), parent, false
        )
        return CategoryViewHolder(binding)
    }

    override fun onBindViewHolder(holder: CategoryViewHolder, position: Int) {
        val item = items[position]
        holder.binding.title.text = item.title

        holder.itemView.setOnClickListener {
            lastselectedPosition = selectedPosition
            selectedPosition = position
            notifyItemChanged(lastselectedPosition)
            notifyItemChanged(selectedPosition)

            Handler(Looper.getMainLooper()).postDelayed({
                val intent = android.content.Intent(context, com.example.coffeonline.Screens.ItemsListActivity::class.java).apply {
                    putExtra("id", item.id.toString())
                    putExtra("title", item.title)
                }
                ContextCompat.startActivity(context, intent, null)
            }, 500)
        }

        if (selectedPosition == position) {
            holder.binding.title.setBackgroundResource(com.example.coffeonline.R.drawable.brown_eidit)
        } else {
            holder.binding.title.setBackgroundResource(com.example.coffeonline.R.drawable.dark_brown_bg)
        }


    }

    override fun getItemCount(): Int =items.size
}