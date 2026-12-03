package com.example.ud07cphrm

import android.os.Bundle
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.DefaultItemAnimator
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.ud07cphrm.adapter.PeliculaAdapter
import com.example.ud07cphrm.databinding.ActivityPeliculaBinding


class PeliculaActivity : AppCompatActivity() {
    private lateinit var binding: ActivityPeliculaBinding
    private lateinit var layoutManager: LinearLayoutManager
    private lateinit var adapter: PeliculaAdapter
    private var listaPeliculas: List<Pelicula> = emptyList()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityPeliculaBinding.inflate(layoutInflater)
        setContentView(binding.root)
        ViewCompat.setOnApplyWindowInsetsListener(binding.main) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        listaPeliculas = PeliculaProvider.listaCarga
        layoutManager = LinearLayoutManager(this)
        binding.rvPeliculas.layoutManager = layoutManager
        binding.rvPeliculas.setHasFixedSize(true)
        binding.rvPeliculas.itemAnimator = DefaultItemAnimator()
        adapter = PeliculaAdapter { pelicula -> onItemSelected(pelicula) }
        binding.rvPeliculas.adapter = adapter
        adapter.submitList(listaPeliculas)
    }

    private fun onItemSelected(pelicula: Pelicula) {
        Toast.makeText(this, "Has pulsado sobre ${pelicula.nombre}", Toast.LENGTH_SHORT).show()
    }


}
