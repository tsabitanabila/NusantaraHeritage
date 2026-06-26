package com.example.nusantaraheritagemarketplace_septiatsabitha

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.nusantaraheritagemarketplace_septiatsabitha.databinding.ItemHeritageBinding

class HeritageAdapter(
    private val listHeritage: List<HeritageItem>,
    private val listener: OnHeritageClickListener
) : RecyclerView.Adapter<HeritageAdapter.ViewHolder>() {

    class ViewHolder(val binding: ItemHeritageBinding) : RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val binding = ItemHeritageBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return ViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val item = listHeritage[position]
        with(holder.binding) {
            ivHeritage.setImageResource(item.imageResId)
            tvCategory.text = item.category
            tvName.text = item.name
            tvLocation.text = item.location
            tvRarity.text = item.getRarity()
            
            root.setOnClickListener {
                listener.onHeritageClick(item)
            }
        }
    }

    override fun getItemCount(): Int = listHeritage.size
}
