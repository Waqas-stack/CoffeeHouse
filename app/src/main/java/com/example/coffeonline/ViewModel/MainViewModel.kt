package com.example.coffeonline.ViewModel

import androidx.lifecycle.LiveData
import androidx.lifecycle.ViewModel
import com.example.coffeonline.Model.PopularModel
import com.example.coffeonline.Repositry.MainRepositry
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject

@HiltViewModel
class MainViewModel @Inject constructor(private val mainRepository: MainRepositry) : ViewModel(){

    fun getCategories() = mainRepository.loadCategories()

    fun getPopular() = mainRepository.loadpoular()

    fun getSpecial() = mainRepository.loadSpecail()

    fun getBestDeal(categoryId: String): LiveData<List<PopularModel>> {
        return mainRepository.loadCategoryItem(categoryId)
    }
}