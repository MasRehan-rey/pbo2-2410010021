# Praktikum PBO 2 Pertemuan 10 -- SiPerpus MVC

## Deskripsi

Proyek ini adalah aplikasi sederhana pengelolaan data buku perpustakaan
menggunakan Java Swing dengan pola Model-View-Controller (MVC) dan Data
Access Object (DAO). Data disimpan sementara di memori menggunakan
`ArrayList` melalui `BukuDaoMemori`.

## Teknologi

-   Java (JDK 21 atau lebih baru)
-   Apache NetBeans
-   Maven
-   Java Swing
-   FlatLaf 3.5.4

## Struktur Proyek

``` text
src/main/java/id/ac/uniska/pbo2/p10/mvc/siperpus/
├── AplikasiBuku.java
├── model/
│   └── Buku.java
├── dao/
│   ├── BukuDao.java
│   └── memori/
│       └── BukuDaoMemori.java
├── view/
│   ├── BukuTableModel.java
│   ├── PanelBuku.java
│   ├── PanelBuku.form
│   ├── DialogBuku.java
│   ├── DialogBuku.form
│   ├── JendelaBuku.java
│   └── JendelaBuku.form
└── controller/
    └── BukuController.java
```

## Pembagian Tanggung Jawab MVC

-   **Model/DAO:** `Buku` menyimpan data buku. `BukuDao` mendefinisikan
    kontrak operasi data. `BukuDaoMemori` mengimplementasikan kontrak
    tersebut dengan penyimpanan `ArrayList`.
-   **View:** `PanelBuku`, `DialogBuku`, `JendelaBuku`, dan
    `BukuTableModel` mengatur tampilan serta penyajian data. View tidak
    mengakses DAO secara langsung.
-   **Controller:** `BukuController` menghubungkan view dengan DAO,
    menangani aksi tambah, ubah, hapus, pencarian, validasi kode
    duplikat, dan memperbarui tampilan.
-   **Aplikasi:** `AplikasiBuku` menjadi titik awal untuk mengatur Look
    and Feel, membuat DAO, merakit controller dan view, serta
    menampilkan jendela utama.

## Fitur

-   Menampilkan daftar buku.
-   Menambahkan, mengubah, dan menghapus data buku.
-   Mencari buku berdasarkan kode, judul, atau penulis.
-   Validasi formulir dan pemeriksaan kode buku duplikat.

## Cara Menjalankan

1.  Buka proyek Maven melalui Apache NetBeans.
2.  Pastikan JDK 21 atau lebih baru telah dikonfigurasi.
3.  Pastikan dependensi FlatLaf tersedia pada `pom.xml`.
4.  Pilih **Clean and Build Project**.
5.  Jalankan `AplikasiBuku.java`.

Aplikasi menggunakan `BukuDaoMemori.denganContoh()` sehingga data contoh
ditampilkan saat pertama dibuka. Data hanya tersimpan di memori dan akan
kembali ke data awal ketika aplikasi dijalankan ulang.

## Hasil Eksperimen Praktikum

Eksperimen dilakukan satu per satu dan kode dikembalikan ke kondisi
semula setelah pengamatan.

### 1. Mengganti `BukuDaoMemori.denganContoh()` menjadi `new BukuDaoMemori()`

Aplikasi tetap dapat dibuka, tetapi tabel kosong karena konstruktor
`BukuDaoMemori` membuat penyimpanan tanpa data contoh. Data contoh hanya
ditambahkan oleh method `denganContoh()`. Kelas yang perlu diperhatikan
adalah `AplikasiBuku` sebagai tempat pemilihan implementasi DAO dan
`BukuDaoMemori` sebagai pengelola data. View dan controller tidak perlu
diubah karena tetap menggunakan interface `BukuDao`.

### 2. Menambahkan buku dengan kode `PBO-001`

Jika kode tersebut sudah digunakan, data ditolak. `BukuController`
memeriksa kode melalui `dao.cariKode()` sebelum menyimpan. Aplikasi
menampilkan pesan kesalahan dan dialog dibuka kembali dengan isian
sebelumnya agar pengguna dapat memperbaiki data tanpa mengisi ulang
formulir.

### 3. Memindahkan pemanggilan `dao.hapus()` ke dalam `PanelBuku`

`PanelBuku` harus mengimpor dan menggunakan `BukuDao` agar dapat
memanggil operasi penghapusan. Hal ini melanggar pemisahan MVC karena
view menjadi bergantung langsung pada lapisan akses data. View
seharusnya hanya mengatur tampilan dan interaksi antarmuka. Operasi
hapus seharusnya ditangani controller, yang memanggil DAO lalu
memperbarui view.

### 4. Menambahkan method `List<Buku> stokHabis()` pada interface `BukuDao`

`BukuDaoMemori` langsung gagal dikompilasi jika belum
mengimplementasikan method baru tersebut. Setiap kelas konkret yang
mengimplementasikan interface wajib memenuhi seluruh kontrak method-nya.
Implementasi DAO lain juga harus menambahkan method tersebut agar tetap
dapat dikompilasi.

### 5. Menambahkan tombol `Cetak` pada `PanelBuku` tanpa membuat event

Tombol akan tampil tetapi tidak melakukan apa pun ketika ditekan karena
belum memiliki listener. Agar berfungsi, `PanelBuku` perlu menyediakan
getter tombol, kemudian `BukuController` memasang listener dan
menentukan aksi yang dijalankan. Logika aksi tidak diletakkan di view
karena pengendalian aksi pengguna merupakan tanggung jawab controller.

## Pertanyaan Refleksi

### 1. Apa perbedaan garis inheritance dan realization pada class diagram?

Inheritance menunjukkan pewarisan antara kelas induk dan kelas turunan.
Notasinya garis utuh dengan ujung segitiga kosong mengarah ke kelas
induk. Kelas turunan mewarisi atribut dan method dari kelas induk.
Realization menunjukkan kelas yang mengimplementasikan interface.
Notasinya garis putus-putus dengan ujung segitiga kosong mengarah ke
interface. Contohnya, `BukuDaoMemori` melakukan realization terhadap
`BukuDao`.

### 2. Mengapa atribut `dao` pada `BukuController` bertipe `BukuDao`, bukan `BukuDaoMemori`?

`BukuDao` adalah interface yang berisi kontrak operasi data, sedangkan
`BukuDaoMemori` hanya salah satu implementasinya. Dengan menggunakan
tipe interface, controller tidak bergantung pada jenis penyimpanan
tertentu. Jika penyimpanan diganti menjadi MySQL, controller tetap dapat
menggunakan kontrak yang sama tanpa perlu bergantung pada kelas
implementasi spesifik. Hal ini membuat aplikasi lebih fleksibel dan
mudah dikembangkan.

### 3. Tanggung jawab apa yang tidak boleh ada di kelas view?

View tidak seharusnya menangani logika bisnis, aturan validasi utama,
atau akses dan manipulasi data melalui DAO secara langsung. View
berfokus pada penyusunan komponen antarmuka, menampilkan data, menerima
input, dan menyediakan komponen atau method yang dapat digunakan
controller. Pemeriksaan kode duplikat serta operasi tambah, ubah, dan
hapus pada DAO ditangani controller atau lapisan model yang sesuai.

### 4. Relasi dan multiplicity apa yang paling penting pada topik kelompok Anda?

Untuk aplikasi SiPerpus, salah satu relasi penting adalah Anggota dengan
Peminjaman. Satu anggota dapat memiliki nol atau banyak peminjaman,
sedangkan setiap peminjaman terkait dengan tepat satu anggota.
Multiplicity-nya adalah `Anggota 1` terhadap `Peminjaman 0..*`. Relasi
Buku dengan DetailPeminjaman juga penting: satu buku dapat muncul pada
nol atau banyak detail peminjaman sepanjang riwayat transaksi, sedangkan
setiap detail peminjaman mengacu pada satu buku. Relasi ini membantu
menentukan struktur tabel dan foreign key.

### 5. Jika penyimpanan diganti MySQL, kelas mana saja yang perlu diubah?

Perubahan utama dilakukan pada lapisan DAO. Implementasi `BukuDaoMemori`
dapat diganti atau dilengkapi dengan `BukuDaoMySQL` yang menjalankan
operasi data menggunakan koneksi dan query SQL. Interface `BukuDao`
sebisa mungkin tetap digunakan selama kontrak operasinya masih sesuai.
`AplikasiBuku` perlu diubah agar menggunakan implementasi DAO MySQL.
`BukuController` dan view pada prinsipnya tidak perlu diubah karena
tetap berkomunikasi melalui interface `BukuDao`.

## Kesimpulan

Praktikum ini memberikan pemahaman mengenai penerapan class diagram ke
kode Java serta pemisahan tanggung jawab menggunakan MVC dan DAO.
Interface DAO membuat controller tidak terikat pada satu jenis
penyimpanan, sedangkan pemisahan model, view, dan controller membuat
aplikasi lebih terstruktur, mudah dipahami, dan mudah dikembangkan.

## Deklarasi Penggunaan AI

Dalam pengerjaan praktikum ini, saya menggunakan **ChatGPT (OpenAI)**
sebagai alat bantu untuk: - Memahami konsep class diagram, MVC, dan
DAO. - Memeriksa struktur paket serta kode Java. - Menganalisis hasil
eksperimen dan menyusun jawaban refleksi. - Membantu menyusun
dokumentasi proyek dalam README.

AI digunakan sebagai pendamping pengerjaan dan pembelajaran.
Implementasi program, pemeriksaan hasil, serta penyesuaian akhir tetap
perlu ditinjau dan diverifikasi oleh saya.

## Git

``` bash
git add .
git commit -m "P10: data buku dengan pola MVC dan DAO di memori"
git push
```
