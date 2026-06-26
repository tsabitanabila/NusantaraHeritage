package com.example.nusantaraheritagemarketplace_septiatsabitha

import android.content.Intent
import android.net.Uri
import android.os.Build
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.nusantaraheritagemarketplace_septiatsabitha.databinding.ActivityDetailBinding

class DetailActivity : AppCompatActivity() {

    private lateinit var binding: ActivityDetailBinding
    private var isFavorite = false
    private var heritageName = ""

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityDetailBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val heritage = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            intent.getParcelableExtra("EXTRA_HERITAGE", HeritageItem::class.java)
        } else {
            @Suppress("DEPRECATION")
            intent.getParcelableExtra("EXTRA_HERITAGE")
        }
        
        heritage?.let { item ->
            heritageName = item.name
            isFavorite = item.isFavorite
            
            // Set judul ke CollapsingToolbar agar muncul saat di-scroll
            binding.collapsingToolbar.title = item.name
            
            binding.ivDetail.setImageResource(item.imageResId)
            binding.tvDetailCategory.text = item.category
            binding.tvDetailDescription.text = item.description
            binding.tvDetailRarity.text = item.getRarity()
            binding.tvDetailLocation.text = item.location
            binding.tvDetailYear.text = "Asal: ${item.year}"
            
            updateFavoriteFAB()

            binding.btnOpenMaps.setOnClickListener {
                startActivity(Intent(Intent.ACTION_VIEW, Uri.parse(item.mapsUrl)))
            }

            binding.btnOpenArticle.setOnClickListener {
                startActivity(Intent(Intent.ACTION_VIEW, Uri.parse(item.articleUrl)))
            }
        }

        binding.fabFavorite.setOnClickListener {
            isFavorite = !isFavorite
            updateFavoriteFAB()
            
            val resultIntent = Intent()
            resultIntent.putExtra("IS_FAVORITE", isFavorite)
            resultIntent.putExtra("HERITAGE_NAME", heritageName)
            setResult(RESULT_OK, resultIntent)
        }

        binding.btnAction.setOnClickListener {
            val shareText = getString(R.string.share_message, heritageName)
            val shareIntent = Intent(Intent.ACTION_SEND).apply {
                type = "text/plain"
                putExtra(Intent.EXTRA_TEXT, shareText)
            }
            startActivity(Intent.createChooser(shareIntent, getString(R.string.share_title)))
        }

        binding.toolbarDetail.setNavigationOnClickListener {
            onBackPressedDispatcher.onBackPressed()
        }
    }

    private fun updateFavoriteFAB() {
        if (isFavorite) {
            binding.fabFavorite.setImageResource(android.R.drawable.btn_star_big_on)
        } else {
            binding.fabFavorite.setImageResource(android.R.drawable.btn_star_big_off)
        }
    }
}
