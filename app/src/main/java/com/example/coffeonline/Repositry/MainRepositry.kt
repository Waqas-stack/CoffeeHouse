package com.example.coffeonline.Repositry

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import com.example.coffeonline.Model.CategoryModel
import com.example.coffeonline.Model.PopularModel
import com.example.coffeonline.Model.SpecialModel
import com.google.firebase.database.FirebaseDatabase
import com.google.firebase.database.Query
import javax.inject.Inject

class MainRepositry @Inject constructor() {

    private val firebaseDatabase = FirebaseDatabase.getInstance()
    private val categoryRef = firebaseDatabase.getReference("Category")

    fun loadCategories() : LiveData<List<CategoryModel>> {
        val liveData = object : LiveData<List<CategoryModel>>() {
            private val listener = categoryRef.addValueEventListener(
                object : com.google.firebase.database.ValueEventListener {
                    override fun onDataChange(snapshot: com.google.firebase.database.DataSnapshot) {
                        val categories = mutableListOf<CategoryModel>()
                        for (child in snapshot.children) {
                            val category = child.getValue(CategoryModel::class.java)
                            category?.let { categories.add(it) }
                        }
                        postValue(categories)
                    }

                    override fun onCancelled(error: com.google.firebase.database.DatabaseError) {
                        // Handle error if needed
                    }
                }
            )

            override fun onInactive() {
                super.onInactive()
                categoryRef.removeEventListener(listener)
            }
        }
        return liveData
    }

    fun loadpoular() : LiveData<List<PopularModel>>{
        val popularRef = firebaseDatabase.getReference("Popular")
        val liveData = object : LiveData<List<PopularModel>>() {
            private val listener = popularRef.addValueEventListener(
                object : com.google.firebase.database.ValueEventListener {
                    override fun onDataChange(snapshot: com.google.firebase.database.DataSnapshot) {
                        val popularItems = mutableListOf<PopularModel>()
                        for (child in snapshot.children) {
                            val popularItem = child.getValue(PopularModel::class.java)
                            popularItem?.let { popularItems.add(it) }
                        }
                        postValue(popularItems)
                    }

                    override fun onCancelled(error: com.google.firebase.database.DatabaseError) {
                        // Handle error if needed
                    }
                }
            )

            override fun onInactive() {
                super.onInactive()
                popularRef.removeEventListener(listener)
            }
        }
        return liveData
    }

    fun loadSpecail(): LiveData<List<SpecialModel>>{
        val specailRef = firebaseDatabase.getReference("Special")
        val liveData = object : LiveData<List<SpecialModel>>() {
            private val listener = specailRef.addValueEventListener(
                object : com.google.firebase.database.ValueEventListener {
                    override fun onDataChange(snapshot: com.google.firebase.database.DataSnapshot) {
                        val specailItems = mutableListOf<SpecialModel>()
                        for (child in snapshot.children) {
                            val specailItem = child.getValue(SpecialModel::class.java)
                            specailItem?.let { specailItems.add(it) }
                        }
                        postValue(specailItems)
                    }

                    override fun onCancelled(error: com.google.firebase.database.DatabaseError) {
                        // Handle error if needed
                    }
                }
            )

            override fun onInactive() {
                super.onInactive()
                specailRef.removeEventListener(listener)
            }
        }
        return liveData
    }


    fun loadCategoryItem(categoryid:String): LiveData<List<PopularModel>> {
        val itemslivedata= MutableLiveData<List<PopularModel>>()
        val itemsRef = firebaseDatabase.getReference("Items")
        val query : Query=itemsRef.orderByChild("categoryId").equalTo(categoryid)

        query.addValueEventListener(object : com.google.firebase.database.ValueEventListener{
            override fun onDataChange(snapshot: com.google.firebase.database.DataSnapshot) {
                val itemsList= mutableListOf<PopularModel>()
                for (child in snapshot.children){
                    val item=child.getValue(PopularModel::class.java)
                    item?.let { itemsList.add(it) }
                }
                itemslivedata.postValue(itemsList)
            }

            override fun onCancelled(error: com.google.firebase.database.DatabaseError) {
                // Handle error if needed
            }
        })
        return itemslivedata
    }
}