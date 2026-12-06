# P11 – Akses Database dengan JDBC

**Mata Kuliah:** Pemrograman Berbasis Objek 2 (PBO 2)  
**Program Studi:** Teknik Informatika  
**Universitas:** Universitas Islam Kalimantan Muhammad Arsyad Al-Banjari

## 1. Deskripsi Praktikum

Praktikum Pertemuan 11 membahas implementasi Java Database Connectivity (JDBC) untuk menghubungkan aplikasi Java dengan database MySQL.

Praktikum ini menggunakan database `pbo2_perpustakaan` dengan menerapkan operasi CRUD (Create, Read, Update, Delete), `PreparedStatement`, `try-with-resources`, serta konfigurasi koneksi database secara terpusat.

## 2. Teknologi yang Digunakan

- Java JDK 21 atau lebih baru
- Apache NetBeans
- Maven
- MySQL / MariaDB
- Laragon
- HeidiSQL
- MySQL Connector/J 8.4.0

## 3. Struktur Database

Database yang digunakan adalah `pbo2_perpustakaan`, dengan empat tabel utama:

| Nama Tabel | Keterangan |
|---|---|
| `buku` | Menyimpan data buku |
| `anggota` | Menyimpan data anggota perpustakaan |
| `peminjaman` | Menyimpan transaksi peminjaman |
| `pengguna` | Menyimpan data pengguna aplikasi |

## 4. Implementasi Program

Program yang dibuat dalam praktikum ini meliputi:

1. `KoneksiDatabase.java` – Mengatur koneksi aplikasi Java dengan MySQL.
2. `UjiKoneksi.java` – Menguji keberhasilan koneksi database.
3. `CrudBukuKonsol.java` – Mengimplementasikan CRUD pada tabel buku.
4. `DemoSqlInjection.java` – Membandingkan keamanan `Statement` dan `PreparedStatement`.
5. `CrudAnggotaKonsol.java` – Mengimplementasikan CRUD pada tabel anggota.

## 5. Jawaban Eksperimen Praktikum 6

### Eksperimen 1

**Pertanyaan:**  
Klik Stop di Laragon, lalu jalankan `UjiKoneksi`. Pesan apa yang muncul?

**Jawaban:**

Ketika MySQL dihentikan melalui Laragon, aplikasi Java tidak dapat membuat koneksi ke database. Program menampilkan pesan dengan awalan:

```text
Koneksi gagal:
```

Detail pesan dapat berbeda bergantung pada versi MySQL Connector/J dan kondisi server. Umumnya, koneksi gagal karena server MySQL tidak aktif atau tidak dapat dijangkau.

### Eksperimen 2

**Pertanyaan:**  
Ganti nama `config.properties` menjadi `config.txt`, lalu jalankan `UjiKoneksi`. Exception apa yang terjadi dan dari method mana?

**Jawaban:**

Exception yang terjadi adalah `IllegalStateException`, yang dilempar dari method `bacaKonfigurasi()` pada class `KoneksiDatabase`, karena program tidak menemukan file `config.properties`.

Pesan yang ditetapkan pada kode:

```text
File config.properties tidak ditemukan.
Salin config.example.properties menjadi config.properties.
```

### Eksperimen 3

**Pertanyaan:**  
Di `CrudBukuKonsol`, ubah kode `PBO-101` menjadi `PBO-001`. Mengapa INSERT ditolak? Constraint apa yang bekerja?

**Jawaban:**

INSERT ditolak karena kode buku `PBO-001` sudah digunakan oleh data buku yang sebelumnya terdapat di dalam database.

Pada tabel `buku`, kolom `kode` memiliki constraint `UNIQUE`, sehingga setiap kode buku harus berbeda dan tidak boleh memiliki nilai duplikat. MySQL akan menolak data yang melanggar constraint tersebut.

### Eksperimen 4

**Pertanyaan:**  
Di method `cariJudul`, apa yang terjadi jika baris `ps.setString(1, "%" + kata + "%")` dihapus?

**Jawaban:**

Program akan mengalami `SQLException` karena parameter pertama pada `PreparedStatement` belum diberikan nilai.

Hal ini terjadi karena query menggunakan tanda tanya (`?`) sebagai parameter pencarian, tetapi program tidak lagi mengisi parameter tersebut menggunakan `setString()`. Akibatnya, perintah SQL tidak dapat dijalankan dengan benar.

## 6. Deklarasi Penggunaan AI

Dalam pengerjaan praktikum PBO 2 Pertemuan 11 ini, saya menggunakan bantuan AI dengan rincian sebagai berikut:

**Alat AI yang digunakan:**  
ChatGPT (OpenAI).

**Keperluan penggunaan AI:**

1. Membantu memahami materi JDBC dan konsep koneksi database MySQL.
2. Memberikan panduan dalam pembuatan struktur project Maven di NetBeans.
3. Membantu memahami implementasi CRUD menggunakan `PreparedStatement`.
4. Memberikan penjelasan mengenai SQL Injection dan `try-with-resources`.
5. Membantu mengidentifikasi serta memperbaiki kesalahan dalam proses pengerjaan program.
6. Membantu menyusun dokumentasi dan jawaban eksperimen praktikum.

Kode dan hasil praktikum tetap diperiksa serta dijalankan secara langsung untuk memastikan kesesuaiannya dengan instruksi modul.

## 7. Kesimpulan

Berdasarkan praktikum yang telah dilakukan, JDBC dapat digunakan untuk menghubungkan aplikasi Java dengan database MySQL serta menjalankan operasi CRUD.

Penggunaan `PreparedStatement` membantu mencegah SQL Injection, sedangkan `try-with-resources` memastikan resource database ditutup secara otomatis setelah digunakan.

Selain itu, konfigurasi database yang terpusat mempermudah pengelolaan koneksi serta menjaga kredensial database agar tidak ditulis langsung di dalam kode program.

---

**Praktikum PBO 2 – Pertemuan 11**  
**Topik: Akses Database dengan JDBC**
