package com.example.nusantaraheritagemarketplace_septiatsabitha

import android.os.Parcelable
import kotlinx.parcelize.Parcelize

abstract class Heritage {
    abstract fun getCategoryDetails(): String
}

@Parcelize
data class HeritageItem(
    val name: String,
    val category: String,
    val year: Int,
    val location: String,
    val description: String,
    val imageResId: Int,
    var isFavorite: Boolean = false,
    val mapsUrl: String = "",
    val articleUrl: String = ""
) : Heritage(), Parcelable {
    override fun getCategoryDetails(): String {
        return "Category: $category"
    }

    fun getRarity(): String {
        return when {
            year < 1900 -> "Sangat Langka"
            year in 1900..2000 -> "Langka"
            else -> "Terlindungi"
        }
    }
}

interface OnHeritageClickListener {
    fun onHeritageClick(heritage: HeritageItem)
}
