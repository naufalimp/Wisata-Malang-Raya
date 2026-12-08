# WISATA MALANG RAYA

## Dokumentasi Struktur Data dan Algoritma

Project Wisata Malang Raya merupakan program yang mengelola data destinasi wisata menggunakan beberapa struktur data dan algoritma. Dokumentasi ini menjelaskan penerapan **Binary Search Tree (BST)** untuk mengelola dan mencari data destinasi serta algoritma **Greedy** untuk menyusun jadwal kunjungan wisata agar tidak terjadi bentrokan waktu.

---

# 1. BINARY SEARCH TREE (BST)

## A. Pengertian

Binary Search Tree (BST) merupakan struktur data berbentuk pohon biner yang digunakan untuk menyimpan dan mengelola data berdasarkan suatu kunci tertentu. Setiap node memiliki maksimal dua anak, yaitu anak kiri dan anak kanan. Dalam program Wisata Malang Raya, BST digunakan untuk menyimpan data destinasi wisata dengan menggunakan nama destinasi sebagai kunci pengurutan secara alfabetis.

## B. Cara Kerja BST dalam Program

BST pada program ini menerapkan aturan bahwa nilai pada anak kiri harus lebih kecil daripada nilai induk, sedangkan nilai pada anak kanan harus lebih besar daripada nilai induk. Perbandingan nama destinasi dilakukan menggunakan metode `compareToIgnoreCase()`, sehingga perbedaan huruf besar dan kecil tidak memengaruhi proses pengurutan.

Proses penyisipan data dilakukan melalui metode `insert()` dan `insertRek()`. Jika pohon masih kosong, data akan ditempatkan sebagai root atau akar pohon. Jika pohon sudah berisi data, program membandingkan nama destinasi baru dengan nama pada node yang sedang diperiksa, kemudian menentukan apakah data harus ditempatkan di sebelah kiri atau kanan. Apabila ditemukan nama destinasi yang sama, data tersebut tidak dimasukkan kembali untuk menghindari duplikasi.

## C. Fitur BST yang Diterapkan

1. **Insert (Penambahan Data)**  
   Digunakan untuk memasukkan data destinasi baru ke dalam BST berdasarkan urutan nama secara alfabetis.

2. **Search (Pencarian Data)**  
   Digunakan untuk mencari destinasi berdasarkan nama. Program menampilkan setiap langkah perbandingan serta arah pencarian, yaitu ke kiri atau ke kanan, sampai data ditemukan atau tidak ditemukan.

3. **Inorder Traversal**  
   Mengunjungi node dengan urutan kiri, akar, kemudian kanan. Hasilnya adalah daftar destinasi yang tersusun secara alfabetis.

4. **Preorder Traversal**  
   Mengunjungi node dengan urutan akar, kiri, kemudian kanan.

5. **Postorder Traversal**  
   Mengunjungi node dengan urutan kiri, kanan, kemudian akar.

6. **Predecessor**  
   Digunakan untuk menemukan destinasi yang tepat berada sebelum suatu nama destinasi dalam urutan inorder.

7. **Successor**  
   Digunakan untuk menemukan destinasi yang tepat berada setelah suatu nama destinasi dalam urutan inorder.

8. **Tampilan Visual Pohon**  
   Digunakan untuk menampilkan struktur BST secara visual dengan posisi anak kanan di atas dan anak kiri di bawah node induk.

9. **Menghitung Tinggi Pohon**  
   Digunakan untuk mengetahui tinggi BST berdasarkan jalur terpanjang dari root menuju node terdalam.

## D. Penerapan dalam Program

Implementasi BST terdapat pada file `BST.java`. Struktur node menggunakan kelas internal `NodeBST` yang menyimpan objek `Destinasi` serta dua penunjuk, yaitu `kiri` dan `kanan`. Dengan penerapan ini, data destinasi dapat dikelola, dicari, ditampilkan, dan diurutkan berdasarkan nama tanpa harus mengurutkan seluruh data secara manual setiap kali dilakukan pencarian.

---

# 2. ALGORITMA GREEDY

## A. Pengertian

Algoritma Greedy merupakan metode penyelesaian masalah dengan memilih keputusan terbaik berdasarkan kondisi yang tersedia pada setiap tahap. Setiap keputusan diambil berdasarkan pilihan yang dianggap paling menguntungkan pada saat itu, dengan harapan menghasilkan solusi yang optimal. Dalam program Wisata Malang Raya, algoritma Greedy diterapkan menggunakan pendekatan Activity Selection untuk menyusun jadwal kunjungan wisata dalam satu hari agar wisatawan dapat mengunjungi sebanyak mungkin destinasi tanpa mengalami bentrokan waktu.

## B. Cara Kerja Greedy dalam Program

Algoritma Greedy pada program ini bekerja dengan memilih destinasi berdasarkan waktu selesai kunjungan yang paling awal. Sebelum proses pemilihan dilakukan, program terlebih dahulu menyaring destinasi yang memiliki jadwal sesuai dengan rentang waktu wisatawan, yaitu waktu mulai destinasi tidak lebih awal dari waktu mulai hari wisata dan waktu selesai destinasi tidak melewati batas akhir hari wisata.

Setelah proses penyaringan, data destinasi diurutkan berdasarkan jam selesai paling awal menggunakan metode Insertion Sort yang terdapat pada `SortingUtil`. Selanjutnya, program memeriksa setiap destinasi berdasarkan urutan tersebut. Destinasi akan dipilih apabila waktu mulainya lebih besar atau sama dengan waktu selesai destinasi terakhir yang telah dipilih. Jika waktu mulai lebih kecil daripada waktu selesai sebelumnya, destinasi akan ditolak karena jadwalnya berbenturan.

## C. Tahapan Penerapan Algoritma Greedy

1. **Penyaringan Kandidat Destinasi**  
   Program memilih destinasi yang memiliki slot waktu di dalam rentang waktu kunjungan wisatawan.

2. **Pengurutan Berdasarkan Waktu Selesai**  
   Destinasi yang memenuhi kriteria diurutkan berdasarkan waktu selesai paling awal menggunakan Insertion Sort dari `SortingUtil`.

3. **Proses Pemilihan Destinasi**  
   Program memilih destinasi pertama yang memenuhi kriteria. Destinasi berikutnya akan dipilih jika waktu mulainya lebih besar atau sama dengan waktu selesai destinasi sebelumnya.

4. **Penolakan Jadwal yang Bentrok**  
   Destinasi yang memiliki waktu mulai lebih kecil daripada waktu selesai destinasi terakhir akan ditolak karena terjadi bentrokan jadwal.

5. **Menampilkan Jadwal Akhir**  
   Program menampilkan daftar destinasi yang berhasil dipilih beserta slot waktu, nama destinasi, wilayah, harga tiket, total biaya tiket, total durasi kunjungan, dan rata-rata rating.

## D. Penerapan dalam Program

Implementasi algoritma Greedy terdapat pada file `GreedyUtil.java`, tepatnya pada metode `jadwalKunjungan()`. Metode ini menerima array data destinasi, waktu mulai hari wisata, dan waktu selesai hari wisata sebagai parameter. Seluruh proses dilakukan secara bertahap mulai dari penyaringan kandidat, pengurutan, pemilihan destinasi, hingga menampilkan hasil jadwal akhir.

Program juga menampilkan status `[PILIH]` untuk destinasi yang memenuhi kriteria dan `[TOLAK]` untuk destinasi yang mengalami bentrokan waktu. Dengan demikian, pengguna dapat memahami alasan suatu destinasi dimasukkan atau tidak dimasukkan ke dalam jadwal kunjungan.

**Catatan:** Perhitungan jadwal dalam program ini mengasumsikan bahwa waktu perjalanan antar destinasi diabaikan. Oleh karena itu, pemilihan jadwal hanya mempertimbangkan waktu mulai dan waktu selesai setiap destinasi.

---

# 3. KESIMPULAN

Penerapan Binary Search Tree (BST) dan algoritma Greedy dalam program Wisata Malang Raya memiliki fungsi yang berbeda tetapi saling mendukung. BST digunakan untuk mengelola, mencari, dan menampilkan data destinasi wisata berdasarkan urutan nama secara alfabetis. Sementara itu, algoritma Greedy digunakan untuk membantu menyusun jadwal kunjungan dengan memilih sebanyak mungkin destinasi yang tidak memiliki bentrokan waktu. Kedua penerapan tersebut membantu program mengelola informasi destinasi sekaligus memberikan rekomendasi jadwal kunjungan wisata yang lebih terstruktur.