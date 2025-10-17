package com.example.coffeonline

import android.os.Bundle
import android.view.View
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.coffeonline.Adapter.CategoryAdapter
import com.example.coffeonline.Adapter.PopularAdapter
import com.example.coffeonline.Adapter.SpecialAdaptaer
import com.example.coffeonline.ViewModel.MainViewModel
import com.example.coffeonline.databinding.ActivityMainBinding
import dagger.hilt.android.AndroidEntryPoint
import kotlin.getValue

@AndroidEntryPoint
class MainActivity : AppCompatActivity() {
    lateinit var binding: ActivityMainBinding

    private val mainViewModel: MainViewModel by viewModels()
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        enableEdgeToEdge()
        setContentView(binding.root)
        InitCategory()
        InitPoular()
        InitSpecail()
    }

    private fun InitCategory(){
        binding.progressBarCategory.visibility= View.VISIBLE
        mainViewModel.getCategories().observeForever{ listCategory->
            binding.recyclerViewCategory.layoutManager= LinearLayoutManager(this, LinearLayoutManager.HORIZONTAL,false)
            binding.progressBarCategory.visibility= View.GONE
            binding.recyclerViewCategory.adapter= CategoryAdapter(listCategory.toMutableList())

        }
        mainViewModel.getCategories()

    }

    private fun InitPoular(){
        binding.progressBarPoular.visibility= View.VISIBLE
        mainViewModel.getPopular().observeForever{ listPopular->
            binding.recyclerViewPopular.layoutManager= LinearLayoutManager(this, LinearLayoutManager.HORIZONTAL,false)
            binding.progressBarPoular.visibility= View.GONE
            binding.recyclerViewPopular.adapter= PopularAdapter(listPopular.toMutableList())
        }
        mainViewModel.getPopular()
    }

    private fun InitSpecail(){
        binding.progressBarspecail.visibility= View.VISIBLE
        mainViewModel.getSpecial().observeForever{ listSpecial->
            binding.recyclerViewspecail.layoutManager= LinearLayoutManager(this, LinearLayoutManager.VERTICAL,false)
            binding.progressBarspecail.visibility= View.GONE
            binding.recyclerViewspecail.adapter= SpecialAdaptaer(listSpecial.toMutableList())
        }
        mainViewModel.getSpecial()
    }

}