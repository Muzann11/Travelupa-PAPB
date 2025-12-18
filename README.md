# Travelupa - Aplikasi Rekomendasi Wisata Android

**Travelupa** adalah aplikasi mobile berbasis Android yang dirancang untuk membantu pengguna menemukan dan menyimpan rekomendasi tempat wisata menarik.

Repository ini dibuat dan dikelola untuk memenuhi tugas modul mata kuliah **Pengembangan Aplikasi Perangkat Bergerak (PAPB)**.

---

## 👨‍💻 Identitas Pengembang (Student)

* **Nama** : Muhammad Fauzan
* **NIM** : 235150201111044
* **Mata Kuliah**: Pemrograman Aplikasi Perangkat Bergerak (PAPB)

---

## 📱 Fitur Utama

Aplikasi ini memiliki beberapa fitur unggulan yang dibangun sesuai standar modul pembelajaran:

1.  **Authentication (Login & Register)**
    * Pengguna dapat mendaftar akun baru dan masuk menggunakan email & password.
    * Terintegrasi langsung dengan **Firebase Authentication**.
2.  **Dashboard Wisata (Real-time)**
    * Menampilkan daftar tempat wisata yang tersimpan di server.
    * Sinkronisasi data otomatis menggunakan **Firebase Firestore**.
3.  **Manajemen Data (CRUD)**
    * Pengguna dapat **menambahkan** tempat wisata baru beserta foto dan deskripsi.
    * Pengguna dapat **menghapus** data wisata.
4.  **Local Storage Support**
    * Menerapkan arsitektur **Room Database** (Entity, DAO) untuk manajemen penyimpanan lokal.
5.  **Modern UI**
    * Antarmuka pengguna dibangun menggunakan **Jetpack Compose**.
    * Navigasi antar layar menggunakan **Navigation Compose**.

---

## 🛠️ Teknologi & Library

Proyek ini dibangun menggunakan teknologi berikut:

* **Bahasa**: Kotlin
* **UI Toolkit**: Jetpack Compose (Material 2)
* **Backend**: Firebase (Auth, Firestore, Storage)
* **Local DB**: Room Database
* **Async**: Kotlin Coroutines & Flow
* **Image Loading**: Coil

---

## 📸 Tangkapan Layar (Screenshots)

| Login Screen | Register Screen | Dashboard | Add Data |
|:---:|:---:|:---:|:---:|
| *(Screenshot Login)* | *(Screenshot Register)* | *(Screenshot Home)* | *(Screenshot Dialog)* |

---

## 🚀 Cara Menjalankan (How to Run)

1.  **Clone Repository**
    ```bash
    git clone [https://github.com/USERNAME_GITHUB_KAMU/NAMA_REPO.git](https://github.com/USERNAME_GITHUB_KAMU/NAMA_REPO.git)
    ```
2.  **Buka di Android Studio**
    * Pilih folder hasil clone.
3.  **Konfigurasi Firebase**
    * File konfigurasi `google-services.json` sudah disertakan dalam repository ini agar aplikasi dapat langsung dijalankan dan dinilai tanpa konfigurasi ulang.
4.  **Run App**
    * Hubungkan device atau emulator, lalu tekan **Run (▶)**.

---

## ⚠️ Catatan

* Aplikasi membutuhkan koneksi internet untuk fitur Firebase.
* Jika terjadi error *build*, lakukan **Clean Project** > **Rebuild Project**.

---

*Dibuat oleh Muhammad Fauzan (235150201111044).*
