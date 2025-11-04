package com.example.homework21

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.example.homework21.databinding.ItemSeriesBinding

class SeriesAdapter(val seriesList: ArrayList<SeriesModel>) : RecyclerView.Adapter<SeriesAdapter.SeriesViewHolder>() {

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): SeriesViewHolder {
        return SeriesViewHolder(ItemSeriesBinding.inflate(
            LayoutInflater.from(parent.context),
            parent, false))
    }

    override fun onBindViewHolder(
        holder: SeriesViewHolder,
        position: Int
    ) {
        holder.onBind(seriesList[position])
    }

    override fun getItemCount() = seriesList.size

    class SeriesViewHolder(private val binding: ItemSeriesBinding) :
        RecyclerView.ViewHolder(binding.root) {
        fun onBind(series: SeriesModel) {
            binding.tvTitle.text = series.title
            binding.tvEpisode.text = series.episode
            binding.tvDate.text = series.date
            binding.tvDay.text = series.day.toString()
            Glide.with(binding.root).load(series.imageUrl).into(binding.tvImage)
        }
     }
}
