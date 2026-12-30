package com.veltix.praktikum10

import android.content.Intent
import android.os.Bundle
import android.util.Log
import android.view.View
import android.widget.Button
import android.widget.ImageView
import android.widget.ProgressBar
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import coil3.load
import coil3.request.error
import coil3.request.placeholder
import kotlinx.coroutines.launch

class DetailActivity : AppCompatActivity() {

    private lateinit var progress: ProgressBar
    private lateinit var tvStatus: TextView
    private lateinit var session: SessionManager

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_detail)

        ApiClient.init(this)
        session = SessionManager(this)

        progress = findViewById(R.id.progress)
        tvStatus = findViewById(R.id.tvStatus)

        findViewById<Button>(R.id.btnBack).setOnClickListener {
            finish()
        }

        val filmId = intent.getIntExtra(EXTRA_ID, -1)
        loadDetail(filmId)
    }

    private fun loadDetail(id: Int) {

        if (id <= 0) {
            progress.visibility = View.GONE
            tvStatus.text = "ID film tidak valid"
            return
        }

        progress.visibility = View.VISIBLE
        tvStatus.text = "Memuat detail film..."

        lifecycleScope.launch {

            try {
                val response = FilmRepository().getFilm(id)

                when (response) {

                    is ApiResult.Success -> {
                        tvStatus.text = ""
                        show(response.data)
                    }

                    is ApiResult.Failure -> {
                        progress.visibility = View.GONE

                        tvStatus.text = response.error.message

                        Log.e(
                            "Film",
                            "Gagal memuat detail id=$id: ${response.error.message}"
                        )

                        // Menangani sesi yang sudah berakhir
                        if (response.error is ApiError.Unauthorized) {
                            session.clear()

                            startActivity(
                                Intent(
                                    this@DetailActivity,
                                    LoginActivity::class.java
                                )
                            )

                            finishAffinity()
                        }
                    }
                }

            } catch (e: Exception) {
                tvStatus.text = "Terjadi kesalahan saat memuat film"
                Log.e("Film", "Gagal memuat detail id=$id", e)

            } finally {
                progress.visibility = View.GONE
            }
        }
    }

    private fun show(film: Film) {

        val info = mutableListOf<String>()

        film.year?.let {
            info.add(it.toString())
        }

        film.runtime?.let {
            info.add("$it menit")
        }

        if (film.rating > 0) {
            info.add("Rating ${film.rating}")
        }

        findViewById<TextView>(R.id.tvTitle).text = film.title

        findViewById<TextView>(R.id.tvInfo).text =
            info.joinToString(" • ")

        findViewById<TextView>(R.id.tvCategories).text =
            film.categories.joinToString(", ") { it.name }

        findViewById<TextView>(R.id.tvTagline).apply {
            text = film.tagline.orEmpty()

            visibility = if (film.tagline.isNullOrBlank()) {
                View.GONE
            } else {
                View.VISIBLE
            }
        }

        findViewById<TextView>(R.id.tvOverview).text =
            film.overview?.takeIf { it.isNotBlank() }
                ?: "Sinopsis belum tersedia"

        findViewById<ImageView>(R.id.ivPoster).load(film.posterUrl) {
            placeholder(android.R.drawable.ic_menu_gallery)
            error(android.R.drawable.ic_menu_gallery)
        }
    }

    companion object {
        const val EXTRA_ID = "extra_id"
    }
}
