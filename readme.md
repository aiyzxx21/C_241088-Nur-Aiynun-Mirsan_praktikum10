# Praktikum 10 – Aplikasi Katalog Film

## Deskripsi Project

Aplikasi Katalog Film merupakan aplikasi Android berbasis Kotlin yang digunakan untuk menampilkan informasi film melalui API. Aplikasi ini dikembangkan sebagai lanjutan dari Praktikum 9 dengan penambahan fitur riwayat aktivitas member.

Aplikasi memungkinkan pengguna melakukan registrasi, login, melihat daftar film, mencari film, melihat detail film, serta melihat riwayat aktivitas setelah berhasil masuk sebagai member.

## Tujuan

1. Mengimplementasikan komunikasi antara aplikasi Android dan REST API.
2. Menerapkan autentikasi member menggunakan login dan registrasi.
3. Mengimplementasikan pengambilan dan penampilan data film.
4. Menerapkan pengelolaan sesi pengguna.
5. Menambahkan fitur riwayat aktivitas member.

## Fitur Aplikasi

- **Registrasi Member:** Membuat akun member baru.
- **Login Member:** Masuk menggunakan akun yang telah terdaftar.
- **Katalog Film:** Menampilkan daftar film dari API.
- **Pencarian Film:** Mencari film berdasarkan judul.
- **Detail Film:** Menampilkan informasi detail film.
- **Muat Ulang:** Memuat kembali daftar film.
- **Riwayat Aktivitas:** Menampilkan riwayat aktivitas member.
- **Logout:** Mengakhiri sesi login member.

## Teknologi yang Digunakan

| Teknologi | Keterangan |
|---|---|
| Android Studio | IDE pengembangan aplikasi |
| Kotlin | Bahasa pemrograman |
| XML | Perancangan antarmuka |
| Retrofit | Komunikasi dengan REST API |
| Gson | Parsing data JSON |
| OkHttp | HTTP client |
| Coroutines | Pengelolaan proses asynchronous |
| SharedPreferences | Penyimpanan sesi member |

## Struktur Project

```text
praktikum10/
├── app/
│   └── src/
│       └── main/
│           ├── java/com/veltix/praktikum10/
│           │   ├── ApiClient.kt
│           │   ├── ApiError.kt
│           │   ├── ApiResult.kt
│           │   ├── AuthModels.kt
│           │   ├── Aktivitas.kt
│           │   ├── DetailActivity.kt
│           │   ├── Film.kt
│           │   ├── FilmAdapter.kt
│           │   ├── FilmApi.kt
│           │   ├── FilmRepository.kt
│           │   ├── FilmViewModel.kt
│           │   ├── LoginActivity.kt
│           │   ├── MainActivity.kt
│           │   ├── RegisterActivity.kt
│           │   ├── RiwayatActivity.kt
│           │   ├── RiwayatAdapter.kt
│           │   ├── SessionManager.kt
│           │   └── UiState.kt
│           ├── res/
│           └── AndroidManifest.xml
├── gradle/
├── screenshots/
├── build.gradle.kts
├── gradle.properties
├── settings.gradle.kts
└── README.md
```

## Dokumentasi Tampilan Aplikasi

Screenshot aplikasi disimpan dalam folder `screenshots/`.

1. Halaman Login
2. Halaman Registrasi
3. Halaman Katalog Film
4. Halaman Detail Film
5. Halaman Riwayat Aktivitas

## Cara Menjalankan Project

1. Clone atau download repository ini.
2. Buka folder project menggunakan Android Studio.
3. Tunggu proses Gradle Sync hingga selesai.
4. Pastikan konfigurasi API dan Service Token telah diatur sesuai kebutuhan.
5. Jalankan aplikasi menggunakan emulator atau perangkat Android.
6. Lakukan registrasi atau login untuk mengakses fitur aplikasi.

## Informasi Project

- **Nama Project:** Praktikum 10 – Katalog Film
- **Package Name:** `com.veltix.praktikum10`
- **Platform:** Android
- **Bahasa Pemrograman:** Kotlin
- **IDE:** Android Studio
- **Jenis Aplikasi:** Aplikasi Katalog Film Berbasis REST API

---

**Praktikum 10 – Pengembangan Aplikasi Android**

