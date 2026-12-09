# SISTEM PEMANDU WISATA MALANG RAYA
### Program Console Java: Sorting, Searching, BST, Greedy, Graph, dan Huffman Coding

---

## 1. DESKRIPSI PROJECT

Sistem Pemandu Wisata Malang Raya merupakan program console berbasis Java yang mengelola 20 data destinasi wisata di wilayah Malang Raya. Program ini dibuat untuk Project Algoritma dan Pemrograman dan menerapkan enam materi: Sorting, Searching, Binary Search Tree (BST), algoritma Greedy, Graph, dan Huffman Coding.

Seluruh algoritma ditulis sendiri menggunakan Java standar, tanpa library eksternal dan tanpa fungsi sorting bawaan seperti `Arrays.sort` atau `Collections.sort`. Semua fitur berjalan menggunakan data yang tertanam (hardcode) di dalam program.

Dalam implementasinya, project ini menggunakan Binary Search Tree (BST) untuk mengelola data destinasi berdasarkan nama secara alfabetis dan algoritma Greedy untuk menyusun jadwal kunjungan berdasarkan waktu selesai paling awal agar jumlah destinasi yang dikunjungi dapat dimaksimalkan tanpa bentrokan waktu.

## 2. STRUKTUR PROGRAM

### A. File Program

Seluruh file berada di folder `src`.

| File | Fungsi |
|---|---|
| `Main.java` | Menjalankan program utama, menampilkan menu, dan menerima input pengguna. |
| `Destinasi.java` | Model data yang menyimpan informasi satu destinasi wisata. |
| `DataDummy.java` | Menyediakan 20 data destinasi dan 26 data jalan antar destinasi. |
| `SortingUtil.java` | Algoritma pengurutan buatan sendiri: Bubble Sort, Selection Sort, Insertion Sort, dan Merge Sort. |
| `SearchUtil.java` | Algoritma pencarian: Sequential Search dan Binary Search. |
| `BST.java` | Mengelola data destinasi menggunakan Binary Search Tree. |
| `GreedyUtil.java` | Menyusun jadwal kunjungan menggunakan algoritma Greedy (Activity Selection). |
| `Graph.java` | Graph dengan adjacency list, BFS, DFS, dan Dijkstra. |
| `Huffman.java` | Pembentukan pohon Huffman, encoding, dan decoding. |

### B. Data Program

Data berasal dari `DataDummy.java`. Harga tiket, rating, jam kunjungan, dan jarak antar destinasi merupakan **data dummy (perkiraan)**, bukan data resmi.

| Data | Jumlah | Keterangan |
|---|---|---|
| Destinasi | 20 | Kode `W01` sampai `W20`. Setiap destinasi memiliki nama, kategori, wilayah, harga tiket, rating, durasi, serta jam mulai dan jam selesai slot kunjungan. |
| Jalan antar destinasi | 26 | Dipakai sebagai sisi (edge) pada Graph, tidak berarah, dengan bobot jarak dalam kilometer. |

Program tidak menyediakan menu untuk menambah data secara manual. Semua data berasal dari `DataDummy.java`.

### C. Menu Utama

```text
1. Tampilkan Semua Destinasi
2. Sorting Destinasi
3. Searching Destinasi
4. Binary Search Tree (BST)
5. Greedy: Jadwal Kunjungan Terbanyak
6. Graph: Peta dan Rute Antar Destinasi
7. Huffman Coding
0. Keluar
```

Menu utama berulang sampai pengguna memilih `0`.

### D. Cara Menjalankan

Lewat terminal (dari dalam folder `src`):

```
javac *.java
java Main
```

Lewat IntelliJ IDEA: buka project, buka `Main.java`, lalu klik tombol Run di samping method `main`.

Program diuji menggunakan Java (JDK) 21.

### E. Pembagian Tugas

| Anggota | File yang dikerjakan |
|---|---|
| Naufal Imam Pamungkas | `Destinasi`, `DataDummy`, `SortingUtil`, `SearchUtil`, `Main` |
| Nina Lathu Hanifa | `BST`, `GreedyUtil` |
| Chelsy Ilovia Rosali Putri | `Graph`, `Huffman` |

---

# 3. BINARY SEARCH TREE (BST)

## A. Pengertian Binary Search Tree

Binary Search Tree (BST) merupakan salah satu struktur data berbentuk pohon biner yang digunakan untuk menyimpan dan mengelola data berdasarkan nilai kunci tertentu. Setiap node memiliki maksimal dua anak, yaitu anak kiri (left child) dan anak kanan (right child).

BST memiliki aturan utama, yaitu nilai pada anak kiri harus lebih kecil daripada nilai induk, sedangkan nilai pada anak kanan harus lebih besar daripada nilai induk.

Pada program ini, BST digunakan untuk menyimpan data destinasi wisata berdasarkan nama destinasi sebagai kunci pengurutan. Dengan demikian, data dapat dicari dan ditampilkan berdasarkan urutan alfabetis.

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

Metode `insert()` digunakan untuk memasukkan destinasi ke dalam pohon. Proses penambahan dilakukan melalui metode rekursif `insertRek()`. Pada program, metode ini dipanggil untuk memasukkan seluruh 20 destinasi dari data program.

Tahapan proses:
- Program memeriksa apakah posisi node masih kosong.
- Jika kosong, destinasi baru dibuat menjadi node.
- Jika tidak kosong, nama destinasi dibandingkan dengan nama pada node saat ini.
- Program menentukan posisi kiri atau kanan berdasarkan hasil perbandingan.
- Jika nama sama, data diabaikan.

### 2. Search (Pencarian Data)

Metode `search(String nama)` digunakan untuk mencari destinasi berdasarkan nama lengkap (tidak membedakan huruf besar dan kecil). Pada menu, pengguna dapat mengetik nama lengkap atau kode destinasi (misalnya `W05`).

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

Jika destinasi adalah data terkecil, program menampilkan pesan bahwa tidak ada predecessor.

### 7. Successor

Metode `successor(String nama)` digunakan untuk mencari destinasi yang tepat berada setelah destinasi tertentu dalam urutan inorder.

Jika node memiliki anak kanan, program mencari node paling kiri pada subpohon kanan. Jika tidak memiliki anak kanan, program menggunakan leluhur terakhir yang dilewati saat bergerak ke kiri.

Jika destinasi adalah data terbesar, program menampilkan pesan bahwa tidak ada successor.

Sebelum predecessor atau successor dicari, program memeriksa dengan metode `ada()` apakah destinasi tersebut ada di dalam pohon.

### 8. Tampilan Visual Pohon

Metode `tampilVisual()` digunakan untuk menampilkan struktur pohon dalam bentuk teks.

Tampilan pohon dibuat dengan posisi anak kanan berada di atas dan anak kiri berada di bawah node induk. Semakin jauh posisi node dari akar, semakin menjorok tampilannya ke kanan. Setiap node diberi label `[ROOT]`, `[R]` (anak kanan), atau `[L]` (anak kiri).

### 9. Menghitung Tinggi Pohon

Metode `tinggi()` digunakan untuk menghitung tinggi BST melalui proses rekursif.

Perhitungan dilakukan dengan membandingkan tinggi subpohon kiri dan kanan, kemudian mengambil nilai terbesar ditambah satu. Jika pohon kosong, tinggi bernilai nol.

## E. Cara Membangun BST pada Program

Menu BST menyediakan dua cara membangun pohon dari 20 data destinasi:

| Cara | Penjelasan | Tinggi pohon |
|---|---|---|
| Sesuai urutan data | Destinasi dimasukkan satu per satu sesuai urutan `W01` sampai `W20`. Pohon cenderung miring ke kanan. | 9 |
| Seimbang | Data diurutkan berdasarkan nama (Merge Sort), lalu dimasukkan mulai dari nilai tengah secara rekursif. | 5 |

Contoh pada cara pertama, empat destinasi pertama dimasukkan sebagai berikut:

| Urutan | Destinasi | Proses perbandingan | Posisi |
|---|---|---|---|
| 1 | Alun-Alun Tugu | Pohon masih kosong | Menjadi root |
| 2 | Kayutangan Heritage | Lebih besar dari Alun-Alun Tugu | Anak kanan Alun-Alun Tugu |
| 3 | Kampung Warna-Warni Jodipan | Lebih besar dari Alun-Alun Tugu, lebih kecil dari Kayutangan Heritage | Anak kiri Kayutangan Heritage |
| 4 | Kampung Tridi | Lebih besar dari Alun-Alun Tugu, lebih kecil dari Kayutangan Heritage, lebih kecil dari Kampung Warna-Warni Jodipan | Anak kiri Kampung Warna-Warni Jodipan |

Tampilan visual pohon seimbang (hasil asli dari program, 20 node, tinggi 5):

```text
                        [R] Taman Rekreasi Sengkaling
                  [R] Selecta
            [R] Predator Fun Park
                        [R] Pantai Tiga Warna
                  [L] Pantai Balekambang
      [R] Museum Brawijaya
                        [R] Museum Angkut
                  [R] Kebun Teh Wonosari
            [L] Kayutangan Heritage
                  [L] Kampung Warna-Warni Jodipan
[ROOT] Kampung Tridi
                        [R] Jatim Park 2
                  [R] Jatim Park 1
            [R] Eco Green Park
                  [L] Coban Rondo
      [L] Coban Pelangi
                        [R] Candi Singosari
                  [R] Batu Night Spectacular
            [L] Alun-Alun Tugu
                  [L] Alun-Alun Kota Batu
```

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

Pada program ini, algoritma Greedy diterapkan menggunakan pendekatan **Activity Selection Problem**. Tujuannya adalah memilih sebanyak mungkin destinasi wisata yang memiliki jadwal kunjungan tidak saling bertabrakan dalam rentang waktu satu hari.

Strategi yang digunakan adalah memilih destinasi berdasarkan waktu selesai paling awal.

## B. Penerapan Greedy dalam Program

Implementasi algoritma Greedy terdapat pada file `GreedyUtil.java`, tepatnya pada metode:

`jadwalKunjungan(Destinasi[] data, int mulaiHari, int selesaiHari)`

Metode tersebut menerima tiga parameter:

| Parameter | Keterangan |
|---|---|
| `data` | Array yang berisi daftar destinasi wisata. |
| `mulaiHari` | Batas waktu mulai kunjungan wisatawan, dalam satuan menit sejak pukul 00.00 (misalnya 08.00 = 480). |
| `selesaiHari` | Batas waktu berakhirnya kunjungan wisatawan, dalam satuan menit sejak pukul 00.00. |

Pada menu, pengguna memasukkan jam dengan format `HH:MM`. Jika hanya menekan Enter, program memakai nilai bawaan 08:00 sampai 20:00.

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

Pengurutan dilakukan menggunakan metode `insertionSort()` dari kelas `SortingUtil`, dengan parameter `SortingUtil.SELESAI` dan urutan menaik (`true`). Insertion Sort bersifat stabil, sehingga destinasi dengan waktu selesai sama tetap berada pada urutan data awalnya.

Tujuan pengurutan ini adalah memberikan prioritas kepada destinasi yang selesai lebih cepat sehingga masih tersedia waktu untuk mengunjungi destinasi berikutnya. Program menampilkan daftar kandidat yang sudah terurut sebelum proses pemilihan dimulai.

### 3. Proses Pemilihan Destinasi

Setelah kandidat diurutkan, program melakukan proses pemilihan menggunakan strategi Greedy.

Program menggunakan variabel `jamTerakhir` untuk menyimpan waktu selesai destinasi terakhir yang berhasil dipilih. Nilai awalnya adalah jam mulai hari wisata.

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

Selama proses pemilihan, program menampilkan label `[PILIH ]` dan `[TOLAK ]` pada setiap destinasi agar pengguna dapat mengetahui alasan suatu destinasi diterima atau ditolak.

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

## E. Hasil Nyata pada Data Program

Hasil berikut diambil dari hasil menjalankan program dengan 20 data destinasi.

**Rentang 08:00 sampai 20:00 (nilai bawaan): 7 destinasi terpilih**

| Urutan | Slot | Destinasi | Wilayah | Tiket (Rp) |
|---|---|---|---|---|
| 1 | 08:00-09:00 | Alun-Alun Tugu | Kota Malang | 0 |
| 2 | 09:00-10:30 | Kampung Warna-Warni Jodipan | Kota Malang | 5.000 |
| 3 | 10:30-11:30 | Candi Singosari | Kab. Malang | 5.000 |
| 4 | 11:30-13:30 | Coban Rondo | Kab. Malang | 35.000 |
| 5 | 14:00-16:00 | Selecta | Kota Batu | 50.000 |
| 6 | 16:00-17:00 | Alun-Alun Kota Batu | Kota Batu | 0 |
| 7 | 17:30-20:00 | Batu Night Spectacular | Kota Batu | 50.000 |

Total tiket Rp 145.000, total durasi 660 menit, rata-rata rating 4,43.

**Rentang 09:00 sampai 15:00: 3 destinasi terpilih**

Kampung Warna-Warni Jodipan (09:00-10:30), Candi Singosari (10:30-11:30), dan Coban Rondo (11:30-13:30), dengan total tiket Rp 45.000, total durasi 270 menit, dan rata-rata rating 4,40.

## F. Analisis Kompleksitas Greedy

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

## G. Catatan dan Batasan Algoritma

Dalam implementasi program ini, penyusunan jadwal hanya mempertimbangkan waktu mulai dan waktu selesai destinasi. Waktu perjalanan dari satu destinasi ke destinasi lainnya belum dimasukkan dalam perhitungan. Akibatnya, jadwal yang dihasilkan tidak selalu realistis untuk destinasi yang jaraknya berjauhan.

Selain itu, strategi Greedy yang digunakan berfokus pada memaksimalkan jumlah destinasi yang dapat dikunjungi, bukan memaksimalkan rating, meminimalkan biaya, atau menentukan jarak perjalanan terpendek.

Dengan asumsi tersebut, pendekatan Activity Selection sesuai untuk menyelesaikan masalah pemilihan jadwal kunjungan tanpa bentrokan waktu.

---

# 5. FITUR LAIN PADA PROJECT

## A. Sorting (`SortingUtil.java`)

Empat algoritma pengurutan ditulis sendiri: Bubble Sort, Selection Sort, Insertion Sort, dan Merge Sort. Pada menu, pengguna memilih algoritma, kriteria (nama, harga tiket, rating, durasi, atau kode), dan arah urutan (ascending atau descending). Program menampilkan tabel sebelum dan sesudah pengurutan, serta jumlah perbandingan yang dilakukan.

`SortingUtil` juga memiliki kriteria jam selesai yang dipakai oleh Greedy. Perbandingan teks menggunakan `compareToIgnoreCase()`, sedangkan proses pengurutannya tetap ditulis sendiri.

## B. Searching (`SearchUtil.java`)

- **Sequential Search:** memeriksa data satu per satu berdasarkan nama atau sebagian nama (tidak membedakan huruf besar dan kecil), dan menampilkan semua hasil yang cocok.
- **Binary Search:** mencari berdasarkan kode atau nama lengkap. Program otomatis memeriksa apakah data sudah terurut. Jika belum, salinan data diurutkan terlebih dahulu dengan Merge Sort (data asli tidak berubah), lalu pencarian dilakukan sambil menampilkan setiap langkahnya.

## C. Graph (`Graph.java`)

Graph tidak berarah dan berbobot, disimpan dengan adjacency list, berisi 20 simpul (destinasi) dan 26 sisi (jalan dengan jarak kilometer). Fitur: tampilan adjacency list, BFS (memakai antrian), DFS (memakai rekursi), dan Dijkstra untuk jalur terpendek (versi array, kompleksitas O(V²)).

Contoh hasil Dijkstra: W01 (Alun-Alun Tugu) ke W16 (Coban Rondo) sejauh 41 km lewat W06 dan W17, serta W01 ke W19 (Pantai Tiga Warna) sejauh 97 km lewat W18.

Penjelasan lengkap ada di [docs/Graph-dan-Huffman.md](docs/Graph-dan-Huffman.md).

## D. Huffman Coding (`Huffman.java`)

Program menampilkan tabel frekuensi karakter, proses pembentukan pohon Huffman, tabel kode, hasil encoding, perbandingan ukuran bit sebelum dan sesudah kompresi, serta proses decoding untuk verifikasi. Teks yang dikompresi dapat berupa gabungan nama seluruh destinasi atau teks yang diketik sendiri.

Contoh hasil pada gabungan nama seluruh destinasi: 2.728 bit menjadi 1.548 bit (hemat 43,26%), dan hasil decoding sama dengan teks asli.

Penjelasan lengkap ada di [docs/Graph-dan-Huffman.md](docs/Graph-dan-Huffman.md).

---

# 6. HUBUNGAN ANTAR FITUR DALAM PROJECT

Seluruh fitur memakai data destinasi yang sama dari `DataDummy.java`, tetapi masing-masing bekerja secara terpisah.

BST dibangun dari data destinasi dan berperan menyusun serta menelusuri data berdasarkan nama secara alfabetis. Struktur ini menyediakan fitur pencarian, penelusuran, predecessor, successor, dan tampilan visual pohon.

Greedy bekerja pada array data destinasi (bukan pada BST) untuk menyusun jadwal kunjungan berdasarkan ketersediaan waktu setiap destinasi. Algoritma ini memilih destinasi dengan waktu selesai paling awal agar jumlah kunjungan yang tidak saling bertabrakan dapat dimaksimalkan, dan memakai Insertion Sort dari `SortingUtil` untuk mengurutkan kandidatnya.

Keduanya merupakan bagian dari penerapan struktur data dan algoritma dalam satu aplikasi pemandu wisata.

---

# 7. KESIMPULAN

Penerapan Sorting, Searching, Binary Search Tree (BST), Greedy, Graph, dan Huffman Coding pada project Sistem Pemandu Wisata Malang Raya menunjukkan bagaimana struktur data dan algoritma dapat digunakan untuk mengelola dan mengolah informasi wisata.

BST membantu mengorganisasi data destinasi berdasarkan nama sehingga proses pencarian dan penelusuran data menjadi lebih terstruktur. Di sisi lain, algoritma Greedy membantu menentukan jadwal kunjungan dengan memilih destinasi yang memiliki waktu selesai paling awal dan tidak mengalami bentrokan jadwal. Graph melengkapinya dengan rute dan jarak antar destinasi, sedangkan Huffman Coding menunjukkan kompresi data teks.

---

**Project:** Sistem Pemandu Wisata Malang Raya  
**Bahasa Pemrograman:** Java  
**Dokumentasi:** BST, Greedy, dan ringkasan seluruh fitur (README ini); Graph dan Huffman ([docs/Graph-dan-Huffman.md](docs/Graph-dan-Huffman.md))
