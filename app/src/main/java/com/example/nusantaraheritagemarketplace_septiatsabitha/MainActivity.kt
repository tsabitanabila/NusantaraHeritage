package com.example.nusantaraheritagemarketplace_septiatsabitha

import android.content.Intent
import android.os.Bundle
import android.view.Menu
import android.view.MenuItem
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.nusantaraheritagemarketplace_septiatsabitha.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity(), OnHeritageClickListener {

    private lateinit var binding: ActivityMainBinding
    private val list = ArrayList<HeritageItem>()
    private var isLinearLayoutManager = true
    private var isFilteredByFavorite = false

    private val resultLauncher = registerForActivityResult(
        ActivityResultContracts.StartActivityForResult()
    ) { result ->
        if (result.resultCode == RESULT_OK) {
            val isFavorite = result.data?.getBooleanExtra("IS_FAVORITE", false) ?: false
            val name = result.data?.getStringExtra("HERITAGE_NAME") ?: ""
            
            list.find { it.name == name }?.isFavorite = isFavorite
            updateFavoriteHeader()
            showRecyclerList()
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setSupportActionBar(binding.toolbar)
        
        if (list.isEmpty()) {
            list.addAll(getListHeritages())
        }
        updateFavoriteHeader()
        showRecyclerList()
    }

    private fun updateFavoriteHeader() {
        val count = list.count { it.isFavorite }
        if (count > 0) {
            binding.tvFavoriteStatus.text = "Kamu memiliki $count warisan favorit ❤️"
            binding.cvFavoriteStatus.setCardBackgroundColor(ContextCompat.getColor(this, R.color.red_soft))
        } else {
            binding.tvFavoriteStatus.text = getString(R.string.favorite_empty_status)
            binding.cvFavoriteStatus.setCardBackgroundColor(ContextCompat.getColor(this, R.color.white))
        }
    }

    private fun getListHeritages(): ArrayList<HeritageItem> {
        val dataName = resources.getStringArray(R.array.heritage_names)
        val dataCategory = resources.getStringArray(R.array.heritage_categories)
        val dataYear = resources.getStringArray(R.array.heritage_years)
        val dataLocation = resources.getStringArray(R.array.heritage_locations)
        val dataDescription = resources.getStringArray(R.array.heritage_descriptions)
        val dataMaps = resources.getStringArray(R.array.heritage_maps_urls)
        val dataArticles = resources.getStringArray(R.array.heritage_article_urls)
        val dataPhoto = resources.obtainTypedArray(R.array.heritage_images)
        
        val listHeritage = ArrayList<HeritageItem>()
        for (i in dataName.indices) {
            listHeritage.add(HeritageItem(
                name = dataName[i],
                category = dataCategory[i],
                year = dataYear[i].toInt(),
                location = dataLocation[i],
                description = dataDescription[i],
                imageResId = dataPhoto.getResourceId(i, -1),
                mapsUrl = dataMaps[i],
                articleUrl = dataArticles[i]
            ))
        }
        dataPhoto.recycle()
        return listHeritage
    }

    private fun showRecyclerList() {
        val displayList = if (isFilteredByFavorite) list.filter { it.isFavorite } else list
        
        binding.rvHeritage.layoutManager = if (isLinearLayoutManager) {
            LinearLayoutManager(this)
        } else {
            GridLayoutManager(this, 2)
        }
        binding.rvHeritage.adapter = HeritageAdapter(displayList, this)
    }

    override fun onCreateOptionsMenu(menu: Menu?): Boolean {
        menuInflater.inflate(R.menu.main_menu, menu)
        return true
    }

    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        when (item.itemId) {
            R.id.action_favorite_filter -> {
                isFilteredByFavorite = !isFilteredByFavorite
                item.setIcon(if (isFilteredByFavorite) android.R.drawable.btn_star_big_on else android.R.drawable.btn_star_big_off)
                showRecyclerList()
            }
            R.id.action_list -> { isLinearLayoutManager = true; showRecyclerList() }
            R.id.action_grid -> { isLinearLayoutManager = false; showRecyclerList() }
        }
        return super.onOptionsItemSelected(item)
    }

    override fun onHeritageClick(heritage: HeritageItem) {
        val intent = Intent(this, DetailActivity::class.java)
        intent.putExtra("EXTRA_HERITAGE", heritage)
        resultLauncher.launch(intent)
    }
}
