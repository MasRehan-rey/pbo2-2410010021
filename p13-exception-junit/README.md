# P13 – Exception Handling dan Unit Test

Proyek Maven praktikum PBO 2 Pertemuan 13 berdasarkan modul UNISKA. Implementasi menggunakan Java 21 dan JUnit 5.

## Menjalankan di Apache NetBeans
1. Ekstrak ZIP.
2. Buka NetBeans → File → Open Project, pilih folder `p13-exception-junit`.
3. Tunggu Maven mengunduh dependensi JUnit.
4. Klik kanan proyek → Test. Tidak ada form Swing yang perlu dibuat.

Alternatif terminal dari folder proyek: `mvn test`.

## Isi proyek
- `model`: Buku, Anggota, Peminjaman.
- `dao` dan `dao.memori`: kontrak DAO dan implementasi memori untuk pengujian tanpa MySQL.
- `service`: aturan peminjaman, custom checked exception, pengembalian, denda, dan perpanjangan.
- `util`: validasi NPM, email, kode buku, dan tahun terbit.
- `src/test`: 17 test Validator, 12 test PeminjamanService, dan 4 test Perpanjangan.

## Aturan perpanjangan
- Menambah 7 hari pada jatuh tempo.
- Hanya boleh satu kali; ditandai dari selisih jatuh tempo terhadap tanggal pinjam yang lebih dari 7 hari.
- Ditolak jika peminjaman tidak ditemukan, sudah dikembalikan, atau tanggal permintaan melewati jatuh tempo.

## Deklarasi penggunaan AI
AI digunakan sebagai alat bantu penyusunan struktur proyek, implementasi method perpanjangan, dan penyusunan unit test berdasarkan Modul Praktikum PBO 2 Pertemuan 13 serta file `PerpanjanganTest.java` yang diberikan. Kode tetap perlu ditinjau dan dijalankan kembali oleh mahasiswa di lingkungan NetBeans.
