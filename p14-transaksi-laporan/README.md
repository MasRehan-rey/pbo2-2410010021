# P14 — SiPerpus: Transaksi, Laporan, dan Uji Kegunaan

## Informasi Proyek

| Keterangan | Detail |
|---|---|
| Mata Kuliah | Pemrograman Berbasis Objek 2 |
| Pertemuan | 14 |
| Nama Proyek | SiPerpus |
| Bahasa Pemrograman | Java |
| IDE | Apache NetBeans |
| Build Tool | Maven |
| Database | MySQL |
| Pengujian | JUnit 5 |

## Deskripsi Proyek

SiPerpus merupakan aplikasi desktop perpustakaan yang dikembangkan menggunakan Java Swing dan menerapkan konsep Object-Oriented Programming.

Pada Pertemuan 14, aplikasi dikembangkan dengan menambahkan fitur transaksi peminjaman dan pengembalian buku, laporan peminjaman, rekap peminjaman per buku, ekspor laporan ke CSV, serta pencetakan laporan.

## Fitur Aplikasi

1. Pengelolaan data buku.
2. Pengelolaan data anggota.
3. Pencatatan transaksi peminjaman buku.
4. Pencatatan pengembalian buku.
5. Perhitungan denda keterlambatan.
6. Laporan daftar peminjaman dengan filter tanggal dan status.
7. Laporan rekap peminjaman per buku.
8. Ekspor laporan ke CSV.
9. Pencetakan laporan.
10. Pengujian menggunakan JUnit.

## Struktur Proyek

```text
p14-transaksi-laporan/
├── src/
│   ├── main/
│   │   └── java/
│   │       └── id/ac/uniska/pbo2/siperpus/
│   │           ├── config/
│   │           ├── controller/
│   │           ├── dao/
│   │           │   ├── jdbc/
│   │           │   └── memori/
│   │           ├── model/
│   │           ├── service/
│   │           ├── util/
│   │           ├── view/
│   │           └── AplikasiSiPerpus.java
│   └── test/
│       └── java/
├── config.example.properties
├── config.properties
├── pom.xml
└── README.md
```

## Persyaratan

- JDK 21 atau lebih baru.
- Apache NetBeans.
- Maven.
- MySQL 8 atau Laragon.
- Microsoft Print to PDF untuk fitur cetak laporan.

## Cara Menjalankan Proyek

### 1. Persiapan Database

1. Jalankan MySQL melalui Laragon atau layanan database yang digunakan.
2. Buat atau pilih database sesuai konfigurasi proyek.
3. Jalankan script SQL `pbo2_perpustakaan.sql` jika tersedia.
4. Pastikan tabel buku, anggota, dan peminjaman sudah tersedia.

### 2. Konfigurasi Database

1. Buka file `config.example.properties`.
2. Salin menjadi `config.properties` jika belum tersedia.
3. Sesuaikan konfigurasi koneksi database, seperti host, port, nama database, username, dan password.
4. Simpan perubahan.

### 3. Membuka Proyek

1. Buka Apache NetBeans.
2. Pilih File → Open Project.
3. Pilih folder `p14-transaksi-laporan`.
4. Tunggu sampai dependency Maven selesai dimuat.

### 4. Menjalankan Aplikasi

1. Pastikan MySQL sudah berjalan.
2. Pastikan konfigurasi database benar.
3. Jalankan kelas `AplikasiSiPerpus`.
4. Aplikasi SiPerpus akan terbuka dan menampilkan halaman Buku, Anggota, Peminjaman, dan Laporan.

### 5. Menjalankan Unit Test

Klik kanan proyek di NetBeans, kemudian pilih **Test**.

Pengujian juga dapat dijalankan melalui terminal:

```bash
mvn clean test
```

Target pengujian sesuai Modul P14 adalah 39 test lulus.

---

# Jawaban Eksperimen Praktikum 6

## 1. Mengapa penggunaan IS NULL diperlukan dan tidak dapat diganti dengan = NULL?

**Jawaban:**

Dalam SQL, NULL menunjukkan nilai yang belum diketahui atau tidak tersedia. Oleh karena itu, NULL tidak dapat dibandingkan menggunakan operator sama dengan (`=`).

Penggunaan `= NULL` tidak menghasilkan kondisi TRUE, sehingga data peminjaman yang belum dikembalikan tidak akan ditemukan.

Untuk memeriksa nilai NULL, digunakan operator `IS NULL`.

Contoh:

```sql
SELECT *
FROM peminjaman
WHERE tanggal_kembali IS NULL;
```

Query tersebut digunakan untuk mendapatkan data peminjaman yang belum dikembalikan.

## 2. Apa pesan yang muncul ketika anggota meminjam sampai empat kali, dan kelas mana yang menghasilkannya?

**Jawaban:**

Berdasarkan aturan bisnis pada `PeminjamanService`, setiap anggota hanya diperbolehkan memiliki maksimal tiga peminjaman aktif.

Ketika anggota mencoba melakukan peminjaman keempat, sistem menolak permintaan tersebut dan menghasilkan pesan:

```text
[Nama Anggota] sudah meminjam 3 buku.
Kembalikan salah satu buku terlebih dahulu.
```

Pesan tersebut dihasilkan oleh kelas `PeminjamanService` melalui exception `AturanPeminjamanException`.

Pemeriksaan dilakukan menggunakan method `jumlahAktif()` sebelum transaksi peminjaman disimpan.

## 3. Mengapa stok buku langsung berubah setelah pengembalian dicatat?

**Jawaban:**

Perubahan stok dilakukan secara otomatis oleh `PeminjamanService`.

Ketika pengembalian berhasil dicatat, service akan memperbarui data peminjaman, menghitung denda apabila terdapat keterlambatan, kemudian menambahkan kembali stok buku sebanyak satu.

Dengan demikian, perubahan stok tidak perlu dilakukan secara manual melalui halaman Buku.

---

# Jawaban Eksperimen Tugas 2

## 1. Mengapa hasil filter status Terlambat dapat berbeda jika dicoba pada hari lain?

**Jawaban:**

Status keterlambatan ditentukan berdasarkan tanggal jatuh tempo dan tanggal acuan saat laporan dijalankan.

Peminjaman dinyatakan terlambat apabila buku belum dikembalikan dan tanggal jatuh temponya sudah melewati tanggal acuan.

Karena tanggal acuan menggunakan `LocalDate.now()`, hasil laporan dapat berubah ketika dijalankan pada hari yang berbeda.

## 2. Apakah kolom Denda pada file CSV dapat dijumlahkan menggunakan rumus SUM di Excel?

**Jawaban:**

Kolom Denda diekspor menggunakan nilai angka dari TableModel, bukan teks yang sudah diformat menjadi mata uang.

Dengan demikian, nilai denda dapat digunakan dalam perhitungan Excel, termasuk rumus SUM, selama Excel membaca kolom tersebut sebagai angka.

Contoh:

```excel
=SUM(I2:I10)
```

Pemisah kolom CSV menggunakan titik koma (`;`) dan file disimpan menggunakan encoding UTF-8.

## 3. Bagaimana hasil pencetakan laporan menggunakan Microsoft Print to PDF?

**Jawaban:**

Fitur cetak menggunakan method `JTable.print()` untuk mencetak tabel laporan.

Pengguna dapat memilih Microsoft Print to PDF sebagai printer sehingga laporan dapat disimpan dalam format PDF.

Judul laporan diberikan melalui parameter pencetakan, sedangkan pengaturan pencetakan tabel digunakan untuk menampilkan nomor halaman.

---

# Deklarasi Penggunaan AI

Dalam pengerjaan tugas individual Pertemuan 14, saya menggunakan bantuan Artificial Intelligence (AI), yaitu ChatGPT dari OpenAI.

AI digunakan sebagai alat bantu dalam:

1. Membantu memahami instruksi dan ketentuan Modul Praktikum PBO 2 Pertemuan 14.
2. Membantu melengkapi dan memeriksa kode program Java.
3. Membantu mengintegrasikan model, DAO, service, controller, dan tampilan aplikasi.
4. Membantu mengidentifikasi serta memperbaiki kesalahan program.
5. Membantu menyusun dokumentasi proyek dan jawaban eksperimen.

Penggunaan AI dilakukan sebagai alat bantu pembelajaran. Pemahaman, pemeriksaan, dan pengujian akhir aplikasi tetap menjadi tanggung jawab mahasiswa.

## Hasil Pengujian

Target pengujian berdasarkan Modul P14:

- [ ] 39 test lulus.
- [ ] Tidak terdapat test yang gagal.
- [ ] Aplikasi dapat dijalankan.
- [ ] Fitur transaksi dan laporan dapat digunakan.

**Catatan:** Hasil aktual pengujian dan screenshot Test Results perlu dilengkapi setelah seluruh pengujian dijalankan di Apache NetBeans.

---

## Penutup

Proyek SiPerpus pada Pertemuan 14 merupakan pengembangan dari proyek pertemuan sebelumnya dengan penambahan fitur transaksi, laporan, ekspor CSV, pencetakan, dan pengujian.

Melalui pengembangan ini, mahasiswa diharapkan mampu menerapkan pemisahan tanggung jawab antara model, DAO, service, controller, dan view serta memahami proses pengujian aplikasi berbasis Java Swing.