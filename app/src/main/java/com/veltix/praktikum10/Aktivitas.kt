
package com.veltix.praktikum10

import com.google.gson.annotations.SerializedName

// Satu baris data aktivitas
data class Aktivitas(
    val id: String,

    @field:SerializedName("film_id")
    val filmId: Int?,

    @field:SerializedName("film_title")
    val filmTitle: String?,

    val action: String,
    val query: String?,

    @field:SerializedName("created_at")
    val createdAt: String
)

// Daftar aktivitas dari server
data class AktivitasListData(
    val items: List<Aktivitas>,
    val total: Int,
    val limit: Int,
    val offset: Int
)
