# Game Tebak Angka (Java Swing)

Game Tebak Angka versi desktop berbasis Java Swing.

## Deskripsi

Game Tebak Angka adalah permainan sederhana di mana pemain harus menebak angka rahasia antara 1-100. Sistem akan memberikan petunjuk apakah tebakan terlalu tinggi atau terlalu rendah hingga pemain menemukan angka yang benar.

## Fitur

- Gameplay interaktif dengan tampilan GUI modern
- Input angka, tombol Tebak & Main Lagi
- Penghitung percobaan
- Skor terbaik (disimpan di file skor_terbaik.txt)
- Riwayat tebakan (dengan scroll)
- Pesan dinamis (warna berbeda untuk benar, terlalu tinggi, terlalu rendah)
- Gradient background dan panel putih
- Dukungan keyboard (Enter untuk menebak)

## Teknologi

- Java 8+ (Swing, AWT)
- Penyimpanan skor: file teks lokal

## Cara Menjalankan

1. Pastikan Java sudah terinstal di komputer Anda
2. Buka terminal/cmd di folder ini
3. Compile:
   ```
   javac TebakAngka.java
   ```
4. Jalankan:
   ```
   java TebakAngka
   ```

## Cara Bermain

1. Sistem memilih angka rahasia antara 1-100
2. Masukkan tebakan Anda di kolom input
3. Klik "Tebak!" atau tekan Enter
4. Sistem memberi petunjuk:
   - Terlalu tinggi: Coba angka lebih kecil
   - Terlalu rendah: Coba angka lebih besar
   - BENAR: Anda menang!
5. Skor terbaik akan tersimpan otomatis
6. Klik "Main Lagi" untuk memulai ulang

## Struktur File

```
PBO_JHODA1/
├── TebakAngka.java        # Source code utama (Java Swing)
├── TebakAngka.class       # Hasil kompilasi
├── skor_terbaik.txt       # File skor terbaik (otomatis dibuat)
├── README.md              # Dokumentasi ini
```

## Catatan

- Tidak memerlukan koneksi internet
- Tidak memerlukan library eksternal
- Semua data lokal
- Jika ingin reset skor terbaik, hapus file skor_terbaik.txt

## Lisensi

Bebas digunakan dan dimodifikasi untuk pembelajaran.

---

Selamat bermain!
