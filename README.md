# EndemikDB

EndemikDB adalah aplikasi Android yang berfungsi sebagai pusat informasi mengenai flora dan fauna endemik. Aplikasi ini memberikan detail lengkap mengenai berbagai spesies, termasuk nama latin, asal, persebaran, deskripsi, serta media pendukung seperti foto dan video.

## Fitur Utama

- **Daftar Spesies**: Menampilkan daftar flora (Tumbuhan) dan fauna (Hewan) endemik secara terpisah.
- **Detail Spesies**: Informasi mendalam untuk setiap spesies termasuk taksonomi (famili, genus), deskripsi lengkap, dan asal-usul.
- **Favorit**: Pengguna dapat menandai spesies tertentu sebagai favorit untuk akses cepat di kemudian hari (disimpan secara lokal menggunakan Room Database).
- **Media**: Integrasi foto dan link video untuk memberikan gambaran visual yang lebih baik mengenai spesies tersebut.
- **Pencarian**: Memudahkan pengguna mencari spesies berdasarkan nama.

## Arsitektur & Teknologi

Aplikasi ini dibangun menggunakan praktik pengembangan Android modern:

- **Bahasa**: Java
- **Database Lokal**: [Room Persistence Library](https://developer.android.com/training/data-storage/room) untuk menyimpan data favorit secara offline.
- **Networking**: [Retrofit](https://square.github.io/retrofit/) & [Gson](https://github.com/google/gson) untuk mengambil data JSON dari remote repository.
- **Image Loading**: [Glide](https://github.com/bumptech/glide) untuk pemuatan gambar yang efisien.
- **UI Components**:
    - `ViewPager2` untuk navigasi antar kategori.
    - `RecyclerView` untuk menampilkan daftar data.
    - `CardView` & `ConstraintLayout` untuk desain UI yang responsif.
    - `Material Design Components`.

## Struktur Proyek

- `ui/`: Berisi Activity dan Fragment untuk antarmuka pengguna.
- `data/`: Berisi konfigurasi database lokal (Room) dan remote (Retrofit).
- `repository/`: Menghubungkan sumber data (lokal & remote) dengan UI.
- `model/`: Kelas data (POJO) untuk mapping JSON dan entitas database.
- `adapter/`: Adapter untuk menampilkan data pada RecyclerView.
- `util/`: Kelas pembantu/helper.

## Persiapan Instalasi

1. Clone repository ini:
   ```bash
   git clone https://github.com/username/EndemikDB.git
   ```
2. Buka proyek menggunakan **Android Studio**.
3. Pastikan koneksi internet tersedia untuk sinkronisasi Gradle.
4. Jalankan aplikasi pada emulator atau perangkat Android fisik.

## Sumber Data
Data spesies diambil dari repository publik: `hendroprwk08/data_endemik`.

---
*Dibuat untuk tujuan edukasi dan pelestarian informasi spesies endemik.*
