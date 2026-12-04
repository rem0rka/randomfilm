package com.example.randomfilm

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    private lateinit var tvFilm: TextView
    private lateinit var allFilms: List<String>
    private val remaining = mutableListOf<String>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        tvFilm = findViewById(R.id.tvFilm)
        val btnNext = findViewById<Button>(R.id.btnNext)
        val btnReset = findViewById<Button>(R.id.btnReset)

        allFilms = resources.getStringArray(R.array.films).toList()
        remaining.addAll(allFilms)

        btnNext.setOnClickListener { showRandomFilm() }
        btnReset.setOnClickListener { resetFilms() }
    }

    private fun showRandomFilm() {
        if (remaining.isEmpty()) {
            tvFilm.text = getString(R.string.no_more_films)
            return
        }
        val index = remaining.indices.random()
        tvFilm.text = remaining.removeAt(index)
    }

    private fun resetFilms() {
        remaining.clear()
        remaining.addAll(allFilms)
        tvFilm.text = getString(R.string.list_reset)
    }
}