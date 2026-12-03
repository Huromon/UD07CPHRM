package com.example.ud07cphrm.adapter

import androidx.recyclerview.widget.RecyclerView.ViewHolder
import com.example.ud07cphrm.R
import com.example.ud07cphrm.Pelicula
import com.bumptech.glide.Glide
import com.bumptech.glide.load.engine.DiskCacheStrategy
import com.example.ud07cphrm.databinding.ItemPeliculaBinding



class PeliculaViewHolder(private val binding: ItemPeliculaBinding) : ViewHolder(binding.root) {
    fun render(pelicula: Pelicula, onClickListener: (Pelicula) -> Unit) {
        binding.tvNombre.text = pelicula.nombre



        Glide.with(binding.imgPoster.context)
            .load(pelicula.imagen)
            .fitCenter()
            .placeholder(R.drawable.ic_pelicula_placeholder)
            .error(R.drawable.ic_pelicula_error)
            .diskCacheStrategy(DiskCacheStrategy.ALL)
            .into(binding.imgPoster)
        binding.root.setOnClickListener {
            onClickListener(pelicula)
        }
    }
}
