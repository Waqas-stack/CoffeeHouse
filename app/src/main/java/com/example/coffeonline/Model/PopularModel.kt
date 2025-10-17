package com.example.coffeonline.Model

import android.media.Rating
import java.io.Serializable

data class PopularModel(
    var title: String = "",
    var description: String = "",
    val picUrl: List<String> = emptyList(),
    val price: Double = 0.0,
    var rating: Double = 0.0,
    var numberinCart: Int = 0,
    var extra: String = ""
): Serializable
