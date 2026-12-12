# P12 – Integrasi GUI dan Database dengan DAO

**Mata Kuliah:** Pemrograman Berbasis Objek 2 (PBO 2)  
**Program Studi:** Teknik Informatika  
**Universitas:** Universitas Islam Kalimantan Muhammad Arsyad Al-Banjari  
**Pertemuan:** 12  
**Topik:** Integrasi GUI dan Database dengan DAO

---

## A. Tujuan Praktikum

Praktikum Pertemuan 12 bertujuan untuk memahami dan menerapkan integrasi antara aplikasi GUI Java dengan database MySQL menggunakan JDBC dan pola Data Access Object (DAO).

Melalui praktikum ini, mahasiswa mempelajari pemisahan tanggung jawab antara Model, View, Controller, dan DAO, sehingga proses pengaksesan database tidak dilakukan secara langsung oleh tampilan maupun controller.

## B. Hasil Implementasi

Pada praktikum ini telah dilakukan beberapa implementasi, yaitu:

1. Membuat kelas `Database.java` untuk mengatur koneksi aplikasi dengan database MySQL.
2. Membuat `DataAksesException.java` untuk menangani kegagalan akses data.
3. Membuat `BukuDaoJdbc.java` sebagai implementasi interface `BukuDao` menggunakan JDBC.
4. Menggunakan `PreparedStatement` untuk menjalankan operasi SQL.
5. Mengubah `BukuController.java` agar dapat menangani kegagalan database.
6. Mengubah `AplikasiBuku.java` dari penggunaan `BukuDaoMemori` menjadi `BukuDaoJdbc`.

Dengan implementasi tersebut, aplikasi SiPerpus dapat menggunakan MySQL sebagai media penyimpanan data buku.

## C. Jawaban Eksperimen Praktikum 6

### 1. Tambahkan satu buku, tutup aplikasi, lalu jalankan lagi. Bandingkan dengan perilaku aplikasi Pertemuan 10.

**Jawaban:**

Pada aplikasi Pertemuan 12, data buku yang ditambahkan akan disimpan secara permanen ke dalam database MySQL melalui implementasi `BukuDaoJdbc`.

Ketika aplikasi ditutup dan dijalankan kembali, data buku yang sebelumnya ditambahkan tetap tersedia karena tersimpan di database.

Hal ini berbeda dengan aplikasi Pertemuan 10 yang menggunakan `BukuDaoMemori`, sehingga data hanya disimpan sementara di dalam List dan akan hilang ketika aplikasi ditutup.

**Kesimpulan:** Penggunaan MySQL memungkinkan data tersimpan secara permanen dan dapat digunakan kembali meskipun aplikasi telah ditutup.

### 2. Pilih buku PBO-001 lalu klik Hapus. Mengapa penghapusan ditolak, dan dari mana pesan tersebut berasal?

**Jawaban:**

Penghapusan buku PBO-001 ditolak karena data buku tersebut masih memiliki hubungan dengan tabel peminjaman melalui foreign key.

Database MySQL mencegah penghapusan data buku yang masih digunakan sebagai referensi pada tabel lain agar integritas data tetap terjaga.

Pesan kesalahan berasal dari penanganan `SQLIntegrityConstraintViolationException` pada method `hapus()` di kelas `BukuDaoJdbc.java`. Exception tersebut kemudian dibungkus menjadi `DataAksesException` dan ditampilkan kepada pengguna melalui `BukuController.java`.

**Kesimpulan:** Foreign key menjaga hubungan antar tabel agar data yang masih memiliki keterkaitan tidak dihapus secara sembarangan.

### 3. Klik Stop di Laragon, lalu klik tombol Cari. Pesan apa yang muncul? Jalankan kembali MySQL setelahnya.

**Jawaban:**

Ketika MySQL dihentikan melalui Laragon, aplikasi tidak dapat melakukan koneksi ke database. Saat tombol Cari ditekan, proses pengambilan data mengalami kegagalan dan menghasilkan `SQLException` dengan penyebab koneksi seperti Communications link failure.

Kesalahan tersebut ditangani oleh `DataAksesException`, kemudian ditampilkan melalui method `jalankan()` pada `BukuController.java`.

Pesan yang ditampilkan adalah informasi bahwa data buku gagal dibaca beserta detail penyebab kegagalan koneksi.

Setelah MySQL dijalankan kembali melalui Laragon, aplikasi dapat kembali melakukan akses ke database.

**Kesimpulan:** Penanganan exception memungkinkan aplikasi memberikan informasi kesalahan kepada pengguna ketika database tidak tersedia.

### 4. Di HeidiSQL, jalankan UPDATE buku SET judul = 'Pro Git Edisi 2' WHERE kode = 'GIT-001', lalu klik Cari di aplikasi. Mengapa tabel langsung berubah?

**Jawaban:**

Tabel pada aplikasi langsung menampilkan perubahan karena aplikasi Pertemuan 12 mengambil data secara langsung dari database MySQL setiap kali proses pencarian dilakukan.

Ketika perintah UPDATE dijalankan melalui HeidiSQL, data judul buku pada database langsung berubah.

Saat tombol Cari ditekan, method `muatData()` pada `BukuController.java` memanggil DAO untuk menjalankan perintah SELECT kembali sehingga data terbaru dari database ditampilkan ke dalam JTable.

**Kesimpulan:** Aplikasi yang menggunakan JDBC dapat membaca perubahan data terbaru dari database tanpa harus menyimpan ulang data secara manual di dalam aplikasi.

### 5. Ganti kembali new BukuDaoJdbc() menjadi BukuDaoMemori.denganContoh(). Apakah aplikasi masih berjalan saat MySQL mati?

**Jawaban:**

Ya, aplikasi tetap dapat berjalan meskipun MySQL dalam keadaan mati apabila implementasi DAO diganti kembali menjadi `BukuDaoMemori.denganContoh()`.

Hal ini karena `BukuDaoMemori` menggunakan penyimpanan data di dalam List pada memori aplikasi dan tidak membutuhkan koneksi ke database MySQL.

Namun, data yang disimpan melalui DAO Memori hanya bersifat sementara dan tidak tersimpan secara permanen seperti penggunaan `BukuDaoJdbc`.

**Kesimpulan:** Penggunaan interface DAO memungkinkan implementasi penyimpanan data diganti tanpa harus mengubah keseluruhan View dan Controller.

---

## D. Kesimpulan Praktikum

Berdasarkan kegiatan Praktikum P12, dapat disimpulkan bahwa integrasi GUI Java dengan database MySQL menggunakan JDBC dan pola DAO dapat mempermudah pengelolaan data serta meningkatkan pemisahan tanggung jawab antar bagian aplikasi.

Penggunaan `BukuDaoJdbc` memungkinkan operasi tambah, tampil, cari, ubah, dan hapus dilakukan secara langsung melalui database MySQL. Selain itu, penggunaan `PreparedStatement` membantu menjalankan query dengan parameter secara lebih aman.

Penerapan `DataAksesException` juga membantu aplikasi menangani kegagalan database dengan menampilkan pesan yang dapat dipahami pengguna.

Melalui praktikum ini, dapat dipahami bahwa penggunaan interface DAO memberikan fleksibilitas dalam mengganti penyimpanan data dari memori ke database tanpa harus mengubah keseluruhan struktur aplikasi.

## E. Deklarasi Penggunaan AI

Dalam pengerjaan Praktikum Pemrograman Berbasis Objek 2 Pertemuan 12, saya menggunakan bantuan Artificial Intelligence (AI), yaitu **ChatGPT dari OpenAI**.

AI digunakan sebagai alat bantu pembelajaran dan pendamping selama proses pengerjaan praktikum, dengan pemanfaatan sebagai berikut:

1. Membantu memahami konsep JDBC, Data Access Object (DAO), dan pemisahan arsitektur MVC.
2. Membantu menjelaskan fungsi serta struktur kode Java yang digunakan dalam praktikum.
3. Memberikan arahan dalam pembuatan kelas `Database.java`, `DataAksesException.java`, dan `BukuDaoJdbc.java`.
4. Membantu mengidentifikasi serta memperbaiki kesalahan kode dan konfigurasi package pada proyek NetBeans.
5. Membantu memahami proses pengujian koneksi database serta penanganan exception.
6. Membantu menyusun dokumentasi hasil eksperimen dan kesimpulan praktikum.

Seluruh proses pengerjaan tetap dilakukan dengan mengikuti instruksi modul praktikum. Penggunaan AI ditujukan untuk membantu pemahaman materi, bukan menggantikan proses pembelajaran dan tanggung jawab mahasiswa dalam mengerjakan praktikum.

**Pernyataan:** Saya menyatakan bahwa penggunaan AI dalam praktikum ini dilakukan secara terbuka sebagai alat bantu pembelajaran dan dokumentasi.

---

**Dokumentasi:** Proyek P12 – Integrasi GUI dan Database dengan DAO.