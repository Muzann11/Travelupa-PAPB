# Travelupa - Aplikasi Rekomendasi Wisata Android

**Travelupa** adalah aplikasi mobile berbasis Android yang dirancang untuk membantu pengguna menemukan dan menyimpan rekomendasi tempat wisata menarik. Aplikasi ini menerapkan fitur autentikasi pengguna, penyimpanan data cloud real-time, dan manajemen data lokal yang efisien.

---

## 👨‍💻 Identitas Pengembang (Developer)

* **Nama** : Muhammad Fauzan
* **NIM** : 235150201111044
* **Kelas**: Pemrograman Aplikasi Perangkat Bergerak (PAPB)

---

## 📱 Fitur Utama

Aplikasi ini memiliki beberapa fitur unggulan yang dibangun menggunakan teknologi Android modern:

1.  **Authentication (Login & Register)**
    * Pengguna dapat mendaftar akun baru dan masuk menggunakan email & password.
    * Terintegrasi langsung dengan **Firebase Authentication** untuk keamanan akun.
2.  **Dashboard Wisata (Real-time)**
    * Menampilkan daftar tempat wisata yang tersimpan di server.
    * Data diperbarui secara otomatis (*real-time*) menggunakan **Firebase Firestore**.
3.  **Manajemen Data (CRUD)**
    * Pengguna dapat **menambahkan** tempat wisata baru beserta foto dan deskripsi.
    * Pengguna dapat **menghapus** data wisata yang sudah tidak diinginkan.
4.  **Local Storage Support**
    * Menerapkan arsitektur **Room Database** (Entity, DAO) untuk persiapan penyimpanan data lokal dan caching gambar.
5.  **Modern UI**
    * Antarmuka pengguna dibangun sepenuhnya menggunakan **Jetpack Compose** (Material Design).
    * Navigasi antar layar yang mulus menggunakan **Navigation Compose**.

---

## 🛠️ Teknologi & Library

Proyek ini dibangun menggunakan:

* **Bahasa**: Kotlin (100%)
* **UI Toolkit**: Jetpack Compose (Material 2)
* **Backend as a Service**: Firebase (Auth, Firestore, Storage)
* **Local Database**: Room Database (SQLite Abstraction)
* **Concurrency**: Kotlin Coroutines & Flow
* **Image Loading**: Coil
* **Architecture**: MVVM (Model-View-ViewModel) concept

---

## 📸 Tangkapan Layar (Screenshots)

| Halaman Login | Halaman Register | Dashboard Utama | Tambah Data |
|:---:|:---:|:---:|:---:|
| *(Tambahkan screenshot Login di sini)* | *(Tambahkan screenshot Register di sini)* | *(Tambahkan screenshot Home di sini)* | *(Tambahkan screenshot Dialog di sini)* |

---

## 🚀 Cara Menjalankan (How to Run)

Ikuti langkah-langkah ini untuk menjalankan proyek di komputer Anda:

1.  **Clone Repository**
    ```bash
    git clone [https://github.com/USERNAME_GITHUB_KAMU/NAMA_REPO.git](https://github.com/USERNAME_GITHUB_KAMU/NAMA_REPO.git)
    ```
2.  **Buka di Android Studio**
    * Buka Android Studio, pilih **Open**, dan arahkan ke folder hasil clone.
3.  **Sinkronisasi Gradle**
    * Tunggu hingga proses *Gradle Sync* selesai.
    * Pastikan koneksi internet stabil untuk mengunduh library Firebase.
4.  **Konfigurasi Firebase**
    * Pastikan file `google-services.json` sudah tersedia di dalam folder `app/`.
    * *(Catatan: File ini sudah disertakan dalam repository untuk keperluan pengujian dosen).*
5.  **Jalankan Aplikasi**
    * Hubungkan HP Android atau nyalakan Emulator.
    * Tekan tombol **Run (▶)**.

---

## ⚠️ Catatan Penting

* Aplikasi ini membutuhkan koneksi internet untuk Login dan mengambil data dari Firebase.
* Jika terjadi error saat build, coba lakukan **Build > Clean Project** lalu **Rebuild Project**.

---

*Dibuat untuk memenuhi Tugas Akhir Mata Kuliah Pemrograman Aplikasi Perangkat Bergerak.*
