# Proyek Individu: Pengembangan Aplikasi Perangkat Bergerak (PAPB)

**Travelupa** adalah aplikasi rekomendasi wisata yang dikembangkan sebagai gabungan modul (pembelajaran) mata kuliah Pengembangan Aplikasi Perangkat Bergerak.

---

## 👨‍🎓 Identitas Mahasiswa

| Informasi | Detail |
| :--- | :--- |
| **Nama Mata Kuliah** | Pengembangan Aplikasi Perangkat Bergerak |
| **Nama Mahasiswa** | Muhammad Fauzan |
| **NIM** | 235150201111044 |
| **Dosen Pengampu** | Ir. Adam Hendra Brata, S.Kom., M.T., M.Sc. |

---

## 📝 Dokumentasi Implementasi per Bab

Repository ini berisi kode sumber (*source code*) yang mencakup implementasi dari Bab 1 hingga Bab 9 sesuai modul pembelajaran:

### ✅ Bab 1: Android Studio
* **Implementasi:** Inisialisasi proyek Android menggunakan Gradle dan struktur folder standar.
* **Lokasi Kode:** Struktur root project, `build.gradle.kts`.

### ✅ Bab 2 & 3: Jetpack Compose (UI Implementation)
* **Implementasi:** Pembuatan antarmuka pengguna (UI) modern menggunakan Declarative UI (Compose).
* **Fitur:** Halaman Login, Register, dan Dashboard Wisata.
* **Lokasi Kode:** `ui/screen/SignInPage.kt`, `ui/screen/LandingPage.kt`.

### ✅ Bab 4: UI State
* **Implementasi:** Penggunaan `remember`, `mutableStateOf`, dan State Hoisting untuk mengelola perubahan data pada tampilan (misal: input text field dan loading state).
* **Lokasi Kode:** `MainActivity.kt` (State management pada variabel `inputEmail`, `isBusy`).

### ✅ Bab 5: Firebase dan REST API
* **Implementasi:** Integrasi backend menggunakan Firebase Services.
    * **Authentication:** Login & Register Email/Password.
    * **Firestore:** Menyimpan dan mengambil data tempat wisata secara *real-time*.
* **Lokasi Kode:** `google-services.json`, `HomeDashboard.kt` (Firestore Logic).

### ✅ Bab 6: Kotlin Coroutines
* **Implementasi:** Menangani proses *asynchronous* (latar belakang) agar UI tidak *freeze* saat mengambil data dari internet/database.
* **Lokasi Kode:** Penggunaan `lifecycleScope.launch` dan `suspend fun` pada proses Login/Register.

### ✅ Bab 7: Jetpack Navigation
* **Implementasi:** Pengaturan alur navigasi antar halaman (Screen) menggunakan `NavHost` dan `NavController`.
* **Alur:** Welcome -> Login -> Register <-> Home (Dashboard).
* **Lokasi Kode:** `MainActivity.kt` (Bagian `NavHost`).

### ✅ Bab 8: Room Database
* **Implementasi:** Penyimpanan data lokal (Local Database) menggunakan arsitektur SQLite Abstraction.
    * **Entity:** Tabel `ImageEntity`.
    * **DAO:** Interface akses data `ImageDao`.
    * **Database:** Konfigurasi `AppDatabase`.
* **Lokasi Kode:** Folder `data/database`, `data/dao`, `data/entity`.

### ✅ Bab 9: CameraX
* **Implementasi:** Fitur akses kamera dalam aplikasi untuk mengambil foto tempat wisata.
* **Lokasi Kode:** `ui/screen/CameraScreen.kt` dan integrasi permission kamera di `AndroidManifest.xml`.

---

## 🚀 Link Project File

Repository ini dapat diakses secara publik untuk keperluan penilaian melalui tautan berikut:

**[https://github.com/Muzann11/Travelupa-PAPB](https://github.com/Muzann11/Travelupa-PAPB)**

---

## 🛠️ Cara Menjalankan (How to Run)

1.  **Clone Repository** ini ke komputer Anda.
2.  Buka project menggunakan **Android Studio** terbaru (mendukung Jetpack Compose).
3.  Pastikan file `google-services.json` sudah ada di folder `app/` (sudah disertakan dalam repo ini).
4.  Lakukan **Sync Gradle**.
5.  Jalankan aplikasi (**Run**) pada Emulator atau Device fisik.

---
*Dibuat oleh Muhammad Fauzan - 2025*
