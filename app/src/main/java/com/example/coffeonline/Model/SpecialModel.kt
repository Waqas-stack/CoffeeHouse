package com.example.coffeonline.Model

import java.io.Serializable

data class SpecialModel(
    val title: String = "",
    val description: String = "",
    val extra: String = "",
    val picUrl: List<String> = emptyList(),
    val price: Double = 0.0,
    val rating: Double = 0.0
): Serializable
