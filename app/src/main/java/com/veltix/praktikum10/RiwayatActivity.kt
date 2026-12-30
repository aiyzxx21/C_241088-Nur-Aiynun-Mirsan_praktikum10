package com.veltix.praktikum10

import android.os.Bundle
import android.view.View
import android.widget.ProgressBar
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import kotlinx.coroutines.launch

class RiwayatActivity : AppCompatActivity() {

    private lateinit var sessionManager: SessionManager
    private lateinit var repository: FilmRepository
    private lateinit var riwayatAdapter: RiwayatAdapter

    private lateinit var rvRiwayat: RecyclerView
    private lateinit var progressBar: ProgressBar
    private lateinit var tvEmptyRiwayat: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_riwayat)

        sessionManager = SessionManager(this)
        repository = FilmRepository()

        if (!sessionManager.isLoggedIn()) {
            finish()
            return
        }

        rvRiwayat = findViewById(R.id.rvRiwayat)
        progressBar = findViewById(R.id.progressBarRiwayat)
        tvEmptyRiwayat = findViewById(R.id.tvEmptyRiwayat)

        riwayatAdapter = RiwayatAdapter()

        rvRiwayat.layoutManager = LinearLayoutManager(this)
        rvRiwayat.adapter = riwayatAdapter

        loadRiwayat()
    }

    private fun loadRiwayat() {
        lifecycleScope.launch {
            progressBar.visibility = View.VISIBLE
            tvEmptyRiwayat.visibility = View.GONE
            rvRiwayat.visibility = View.GONE

            when (val result = repository.getActivities()) {
                is ApiResult.Success -> {
                    val aktivitas = result.data.items
                    riwayatAdapter.updateData(aktivitas)

                    if (aktivitas.isEmpty()) {
                        tvEmptyRiwayat.text =
                            "Belum ada riwayat aktivitas"
                        tvEmptyRiwayat.visibility = View.VISIBLE
                    } else {
                        rvRiwayat.visibility = View.VISIBLE
                    }
                }

                is ApiResult.Failure -> {
                    tvEmptyRiwayat.text =
                        "Gagal mengambil riwayat aktivitas"
                    tvEmptyRiwayat.visibility = View.VISIBLE
                }
            }

            progressBar.visibility = View.GONE
        }
    }
}
