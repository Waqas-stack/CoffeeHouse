package com.example.coffeonline.Screens

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.lifecycle.Observer
import androidx.recyclerview.widget.GridLayoutManager
import com.example.coffeonline.Adapter.PopularAdapter
import com.example.coffeonline.R
import com.example.coffeonline.ViewModel.MainViewModel
import com.example.coffeonline.databinding.ActivityItemsListBinding
import dagger.hilt.android.AndroidEntryPoint
import kotlin.getValue


@AndroidEntryPoint
class ItemsListActivity : AppCompatActivity() {
    lateinit var binding: ActivityItemsListBinding
    private val mainViewModel: MainViewModel by viewModels()
    private var id: String=""
    private var title: String=""

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityItemsListBinding.inflate(layoutInflater)
        enableEdgeToEdge()
        setContentView(binding.root)
        getBundle()
        InitList()

    }

    private fun getBundle(){
       id= intent.getStringExtra("id")!!
       title= intent.getStringExtra("title")!!

         binding.CategoryTitile.text=title

    }

    private fun InitList(){
        binding.apply {
            progressBar.visibility= android.view.View.VISIBLE
            mainViewModel.getBestDeal(id).observe(this@ItemsListActivity, Observer{ listItems->
                listview.layoutManager= GridLayoutManager(this@ItemsListActivity, 2)
                progressBar.visibility= android.view.View.GONE
                listview.adapter= PopularAdapter(listItems.toMutableList())
            })
            backbtn.setOnClickListener {
                finish()
            }
        }
    }
}