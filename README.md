# WISATA MALANG RAYA
### Aplikasi Pengelolaan Data dan Penjadwalan Destinasi Wisata

---

## 1. DESKRIPSI PROJECT

Wisata Malang Raya merupakan program berbasis Java yang dirancang untuk mengelola informasi destinasi wisata di wilayah Malang Raya. Program ini menerapkan beberapa konsep struktur data dan algoritma untuk membantu proses pengelolaan, pencarian, pengurutan, serta penyusunan jadwal kunjungan wisata.

Dalam implementasinya, project ini menggunakan Binary Search Tree (BST) untuk mengelola data destinasi berdasarkan nama secara alfabetis dan algoritma Greedy untuk menyusun jadwal kunjungan berdasarkan waktu selesai paling awal agar jumlah destinasi yang dikunjungi dapat dimaksimalkan tanpa bentrokan waktu.

## 2. STRUKTUR PROGRAM

Berikut merupakan beberapa file utama dalam project Wisata Malang Raya:

| File | Fungsi |
|---|---|
| `Main.java` | Menjalankan program utama dan mengelola menu aplikasi. |
| `Destinasi.java` | Menyimpan informasi destinasi wisata. |
| `DataDummy.java` | Menyediakan data awal destinasi wisata. |
| `BST.java` | Mengelola data destinasi menggunakan Binary Search Tree. |
| `GreedyUtil.java` | Menyusun jadwal kunjungan menggunakan algoritma Greedy. |
| `SortingUtil.java` | Menyediakan metode pengurutan data, termasuk Insertion Sort. |
| `SearchUtil.java` | Menangani proses pencarian data. |
| `Graph.java` | Mengelola struktur data Graph. |
| `Huffman.java` | Mengimplementasikan algoritma Huffman. |

---

# 3. BINARY SEARCH TREE (BST)

## A. Pengertian Binary Search Tree

Binary Search Tree (BST) merupakan salah satu struktur data berbentuk pohon biner yang digunakan untuk menyimpan dan mengelola data berdasarkan nilai kunci tertentu. Setiap node memiliki maksimal dua anak, yaitu anak kiri (left child) dan anak kanan (right child).

BST memiliki aturan utama, yaitu nilai pada anak kiri harus lebih kecil daripada nilai induk, sedangkan nilai pada anak kanan harus lebih besar daripada nilai induk.

Pada program Wisata Malang Raya, BST digunakan untuk menyimpan data destinasi wisata berdasarkan nama destinasi sebagai kunci pengurutan. Dengan demikian, data dapat dicari, ditambahkan, dan ditampilkan berdasarkan urutan alfabetis.

## B. Struktur BST dalam Program

Implementasi BST terdapat pada file `BST.java`. Struktur ini menggunakan kelas internal `NodeBST` yang berfungsi sebagai tempat penyimpanan satu objek destinasi beserta penunjuk ke anak kiri dan anak kanan.

Komponen utama dalam struktur BST:

| Komponen | Fungsi |
|---|---|
| `NodeBST` | Menyimpan data destinasi dan hubungan antarnode. |
| `Destinasi data` | Menyimpan objek destinasi wisata. |
| `NodeBST kiri` | Menunjuk node anak sebelah kiri. |
| `NodeBST kanan` | Menunjuk node anak sebelah kanan. |
| `root` | Menjadi akar atau node utama dalam pohon. |
| `jumlah` | Menyimpan jumlah node yang berhasil dimasukkan. |
| `urut` | Membantu penomoran hasil traversal. |

## C. Aturan Penyusunan BST

Penyusunan data dalam BST dilakukan berdasarkan perbandingan nama destinasi menggunakan metode `compareToIgnoreCase()`.

Aturan penempatannya adalah:

1. Jika nama destinasi baru lebih kecil daripada nama pada node saat ini, data ditempatkan ke sebelah kiri.
2. Jika nama destinasi baru lebih besar, data ditempatkan ke sebelah kanan.
3. Jika nama destinasi sama, data tidak dimasukkan kembali sehingga tidak terjadi duplikasi nama.

Perbandingan tidak membedakan huruf besar dan kecil.

## D. Fitur dan Metode BST

### 1. Insert (Penambahan Data)

Metode `insert()` digunakan untuk memasukkan destinasi baru ke dalam pohon. Proses penambahan dilakukan melalui metode rekursif `insertRek()`.

Tahapan proses:
- Program memeriksa apakah posisi node masih kosong.
- Jika kosong, destinasi baru dibuat menjadi node.
- Jika tidak kosong, nama destinasi dibandingkan dengan nama pada node saat ini.
- Program menentukan posisi kiri atau kanan berdasarkan hasil perbandingan.
- Jika nama sama, data diabaikan.

### 2. Search (Pencarian Data)

Metode `search(String nama)` digunakan untuk mencari destinasi berdasarkan nama.

Proses pencarian dimulai dari root, kemudian nama yang dicari dibandingkan dengan nama pada node saat ini.

- Jika nama sama, data ditemukan.
- Jika nama lebih kecil, pencarian dilanjutkan ke anak kiri.
- Jika nama lebih besar, pencarian dilanjutkan ke anak kanan.
- Jika mencapai node kosong (`null`), data dinyatakan tidak ditemukan.

Program juga menampilkan langkah pencarian, hasil perbandingan, dan arah perpindahan node sehingga proses pencarian dapat diamati secara langsung.

### 3. Inorder Traversal

Metode `inorder()` digunakan untuk menampilkan seluruh data dengan urutan:

**Kiri → Akar → Kanan**

Karena BST disusun berdasarkan nama destinasi, traversal inorder menghasilkan daftar destinasi secara alfabetis.

### 4. Preorder Traversal

Metode `preorder()` digunakan untuk menampilkan data dengan urutan:

**Akar → Kiri → Kanan**

Traversal ini menampilkan node induk terlebih dahulu sebelum mengunjungi anak-anaknya.

### 5. Postorder Traversal

Metode `postorder()` digunakan untuk menampilkan data dengan urutan:

**Kiri → Kanan → Akar**

Traversal ini mengunjungi kedua anak terlebih dahulu sebelum menampilkan node induk.

### 6. Predecessor

Metode `predecessor(String nama)` digunakan untuk mencari destinasi yang tepat berada sebelum destinasi tertentu dalam urutan inorder.

Jika node memiliki anak kiri, program mencari node paling kanan pada subpohon kiri. Jika tidak memiliki anak kiri, program menggunakan leluhur terakhir yang dilewati saat bergerak ke kanan.

### 7. Successor

Metode `successor(String nama)` digunakan untuk mencari destinasi yang tepat berada setelah destinasi tertentu dalam urutan inorder.

Jika node memiliki anak kanan, program mencari node paling kiri pada subpohon kanan. Jika tidak memiliki anak kanan, program menggunakan leluhur terakhir yang dilewati saat bergerak ke kiri.

### 8. Tampilan Visual Pohon

Metode `tampilVisual()` digunakan untuk menampilkan struktur pohon dalam bentuk teks.

Tampilan pohon dibuat dengan posisi anak kanan berada di atas dan anak kiri berada di bawah node induk. Semakin jauh posisi node dari akar, semakin menjorok tampilannya ke kanan.

### 9. Menghitung Tinggi Pohon

Metode `tinggi()` digunakan untuk menghitung tinggi BST melalui proses rekursif.

Perhitungan dilakukan dengan membandingkan tinggi subpohon kiri dan kanan, kemudian mengambil nilai terbesar ditambah satu. Jika pohon kosong, tinggi bernilai nol.

## E. Contoh Ilustrasi BST

Misalnya terdapat beberapa nama destinasi yang dimasukkan ke dalam BST secara berurutan:

- Alun-Alun
- Bromo
- Coban Rondo
- Jatim Park

Ilustrasi berikut menggambarkan prinsip penyusunan node berdasarkan urutan alfabetis:

```text
          Alun-Alun
                \
                Bromo
                    \
                    Coban Rondo
                         \
                         Jatim Park
```

Contoh tersebut merupakan ilustrasi konsep penyisipan berdasarkan urutan nama, bukan bentuk pohon aktual dari seluruh data program.

## F. Analisis Kompleksitas BST

Kompleksitas BST bergantung pada bentuk dan keseimbangan pohon.

| Operasi | Rata-rata | Kondisi Terburuk |
|---|---|---|
| Insert | O(log n) | O(n) |
| Search | O(log n) | O(n) |
| Inorder Traversal | O(n) | O(n) |
| Preorder Traversal | O(n) | O(n) |
| Postorder Traversal | O(n) | O(n) |
| Menghitung Tinggi | O(n) | O(n) |

Keterangan:
- `n` merupakan jumlah node dalam BST.
- Kompleksitas rata-rata O(log n) berlaku ketika struktur pohon relatif seimbang.
- Kompleksitas terburuk O(n) terjadi ketika pohon membentuk struktur menyerupai rantai.

---

# 4. ALGORITMA GREEDY

## A. Pengertian Algoritma Greedy

Algoritma Greedy merupakan metode penyelesaian masalah yang mengambil keputusan berdasarkan pilihan terbaik pada setiap tahap. Setiap keputusan dibuat berdasarkan kondisi yang sedang dihadapi tanpa harus mencoba seluruh kemungkinan solusi.

Pada program Wisata Malang Raya, algoritma Greedy diterapkan menggunakan pendekatan **Activity Selection Problem**. Tujuannya adalah memilih sebanyak mungkin destinasi wisata yang memiliki jadwal kunjungan tidak saling bertabrakan dalam rentang waktu satu hari.

Strategi yang digunakan adalah memilih destinasi berdasarkan waktu selesai paling awal.

## B. Penerapan Greedy dalam Program

Implementasi algoritma Greedy terdapat pada file `GreedyUtil.java`, tepatnya pada metode:

`jadwalKunjungan(Destinasi[] data, int mulaiHari, int selesaiHari)`

Metode tersebut menerima tiga parameter:

| Parameter | Keterangan |
|---|---|
| `data` | Array yang berisi daftar destinasi wisata. |
| `mulaiHari` | Batas waktu mulai kunjungan wisatawan. |
| `selesaiHari` | Batas waktu berakhirnya kunjungan wisatawan. |

Berdasarkan parameter tersebut, program memproses data destinasi untuk menghasilkan jadwal kunjungan yang tidak mengalami bentrokan waktu.

## C. Tahapan Kerja Algoritma Greedy

### 1. Penyaringan Kandidat Destinasi

Program terlebih dahulu memeriksa seluruh destinasi yang tersedia.

Destinasi dimasukkan sebagai kandidat apabila memenuhi dua kondisi:

- Waktu mulai destinasi lebih besar atau sama dengan waktu mulai hari wisata.
- Waktu selesai destinasi lebih kecil atau sama dengan batas akhir hari wisata.

Destinasi yang tidak memenuhi ketentuan tersebut tidak dimasukkan ke dalam daftar kandidat.

Jika tidak ada kandidat yang memenuhi kriteria, program menampilkan informasi bahwa tidak terdapat destinasi yang sesuai dengan rentang waktu.

### 2. Pengurutan Berdasarkan Waktu Selesai

Setelah proses penyaringan, kandidat destinasi diurutkan berdasarkan waktu selesai paling awal.

Pengurutan dilakukan menggunakan metode `insertionSort()` dari kelas `SortingUtil`, dengan parameter `SortingUtil.SELESAI` dan urutan menaik (`true`).

Tujuan pengurutan ini adalah memberikan prioritas kepada destinasi yang selesai lebih cepat sehingga masih tersedia waktu untuk mengunjungi destinasi berikutnya.

### 3. Proses Pemilihan Destinasi

Setelah kandidat diurutkan, program melakukan proses pemilihan menggunakan strategi Greedy.

Program menggunakan variabel `jamTerakhir` untuk menyimpan waktu selesai destinasi terakhir yang berhasil dipilih.

Aturan pemilihan:

- Jika waktu mulai destinasi berikutnya lebih besar atau sama dengan `jamTerakhir`, destinasi dipilih.
- Jika waktu mulai destinasi berikutnya lebih kecil daripada `jamTerakhir`, destinasi ditolak karena mengalami bentrokan waktu.

Setiap destinasi yang dipilih akan memperbarui nilai `jamTerakhir` menggunakan waktu selesai destinasi tersebut.

### 4. Penentuan Hasil Akhir

Setelah seluruh kandidat diperiksa, program menampilkan jadwal akhir yang berisi destinasi terpilih.

Informasi yang ditampilkan meliputi:
- Nomor urut kunjungan.
- Slot waktu kunjungan.
- Nama destinasi.
- Wilayah destinasi.
- Harga tiket.
- Total biaya tiket.
- Total durasi kunjungan.
- Rata-rata rating destinasi.

Program juga menampilkan status `[PILIH]` dan `[TOLAK]` selama proses pemilihan berlangsung agar pengguna dapat mengetahui alasan suatu destinasi diterima atau ditolak.

## D. Contoh Simulasi Algoritma Greedy

Misalnya wisatawan memiliki waktu kunjungan dari pukul 08.00 sampai 15.00.

Terdapat beberapa kandidat destinasi dengan jadwal sebagai berikut:

| Destinasi | Jam Mulai | Jam Selesai |
|---|---|---|
| Destinasi A | 08.00 | 10.00 |
| Destinasi B | 09.00 | 11.00 |
| Destinasi C | 10.00 | 12.00 |
| Destinasi D | 12.00 | 14.00 |

Setelah diurutkan berdasarkan waktu selesai paling awal, proses pemilihannya adalah:

1. Destinasi A dipilih karena menjadi kandidat dengan waktu selesai paling awal.
2. Destinasi B ditolak karena mulai pukul 09.00, sedangkan destinasi A baru selesai pukul 10.00.
3. Destinasi C dipilih karena mulai pukul 10.00, tepat saat destinasi A selesai.
4. Destinasi D dipilih karena mulai pukul 12.00, tepat saat destinasi C selesai.

Hasil jadwal:

| Urutan | Destinasi | Jadwal | Status |
|---|---|---|---|
| 1 | Destinasi A | 08.00–10.00 | Dipilih |
| 2 | Destinasi B | 09.00–11.00 | Ditolak |
| 3 | Destinasi C | 10.00–12.00 | Dipilih |
| 4 | Destinasi D | 12.00–14.00 | Dipilih |

Dengan demikian, algoritma Greedy menghasilkan tiga destinasi yang dapat dikunjungi tanpa bentrokan waktu.

*Catatan: Simulasi ini merupakan contoh ilustrasi untuk menjelaskan cara kerja algoritma, bukan hasil keluaran aktual dari data program.*

## E. Analisis Kompleksitas Greedy

Misalkan:
- `n` = jumlah seluruh destinasi.
- `k` = jumlah destinasi yang memenuhi rentang waktu kunjungan.

Kompleksitas setiap tahap adalah:

| Tahapan | Kompleksitas |
|---|---|
| Penyaringan kandidat | O(n) |
| Menyalin kandidat | O(k) |
| Insertion Sort | O(k²) pada kondisi terburuk |
| Proses pemilihan | O(k) |
| Menampilkan hasil | O(k) |

Dengan demikian, kompleksitas keseluruhan pada kondisi terburuk didominasi oleh proses Insertion Sort, yaitu O(n + k²). Karena jumlah kandidat tidak melebihi jumlah seluruh destinasi, kompleksitas terburuknya dapat dinyatakan sebagai O(n²).

## F. Catatan dan Batasan Algoritma

Dalam implementasi program ini, penyusunan jadwal hanya mempertimbangkan waktu mulai dan waktu selesai destinasi. Waktu perjalanan dari satu destinasi ke destinasi lainnya belum dimasukkan dalam perhitungan.

Selain itu, strategi Greedy yang digunakan berfokus pada memaksimalkan jumlah destinasi yang dapat dikunjungi, bukan memaksimalkan rating, meminimalkan biaya, atau menentukan jarak perjalanan terpendek.

Dengan asumsi tersebut, pendekatan Activity Selection sesuai untuk menyelesaikan masalah pemilihan jadwal kunjungan tanpa bentrokan waktu.

---

# 5. HUBUNGAN BST DAN GREEDY DALAM PROJECT

BST dan Greedy memiliki fungsi yang berbeda dalam aplikasi Wisata Malang Raya.

BST berperan dalam pengelolaan data destinasi berdasarkan nama secara alfabetis. Struktur ini menyediakan fitur penambahan, pencarian, penelusuran, serta pengurutan data berdasarkan nama.

Sementara itu, Greedy digunakan untuk membantu wisatawan menyusun jadwal kunjungan berdasarkan ketersediaan waktu setiap destinasi. Algoritma ini memilih destinasi dengan waktu selesai paling awal agar jumlah kunjungan yang tidak saling bertabrakan dapat dimaksimalkan.

Keduanya merupakan bagian dari penerapan struktur data dan algoritma dalam satu aplikasi pengelolaan destinasi wisata.

---

# 6. KESIMPULAN

Penerapan Binary Search Tree (BST) dan algoritma Greedy pada project Wisata Malang Raya menunjukkan bagaimana struktur data dan algoritma dapat digunakan untuk menyelesaikan kebutuhan pengelolaan informasi wisata.

BST membantu mengorganisasi data destinasi berdasarkan nama sehingga proses pencarian dan penelusuran data menjadi lebih terstruktur. Di sisi lain, algoritma Greedy membantu menentukan jadwal kunjungan dengan memilih destinasi yang memiliki waktu selesai paling awal dan tidak mengalami bentrokan jadwal.

Melalui kedua penerapan tersebut, program Wisata Malang Raya tidak hanya berfungsi sebagai pengelola informasi destinasi, tetapi juga menyediakan mekanisme penyusunan jadwal kunjungan wisata yang lebih teratur.

---

**Project:** Wisata Malang Raya  
**Bahasa Pemrograman:** Java  
**Dokumentasi:** Binary Search Tree (BST) dan Algoritma Greedy