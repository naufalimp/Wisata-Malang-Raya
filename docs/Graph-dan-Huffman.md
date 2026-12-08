# Graph dan Huffman Coding

**Proyek:** Sistem Pemandu Wisata Malang Raya
**Penanggung jawab bagian:** Chelsy Ilovia Rosali Putri (202510370110052)
**File kode:** `Graph.java`, `Huffman.java`

---

## 1. Graph

### 1.1 Representasi

Setiap destinasi wisata menjadi satu **simpul** (vertex), dan jalan antar destinasi menjadi **sisi** (edge) dengan bobot berupa jarak dalam kilometer. Graph bersifat **tidak berarah** karena jalan bisa dilewati dua arah.

Graph disimpan dengan **adjacency list**:

```java
private ArrayList<int[]>[] adj;   // adj[i] = daftar {tetangga, jarak km}
```

Alasan memilih adjacency list: graph ini jarang (tiap destinasi hanya terhubung ke 1 sampai 8 destinasi lain), sehingga matrix 20 x 20 akan banyak berisi nol dan boros memori.

Data: 20 simpul (W01 sampai W20) dan 26 sisi. Jarak antar destinasi adalah data dummy (perkiraan).

### 1.2 BFS (Breadth-First Search)

BFS menelusuri graph **per level** menggunakan **antrian (queue)**: tetangga terdekat diproses lebih dulu sebelum yang lebih jauh.

Langkah:
1. Masukkan simpul awal ke antrian dan tandai sudah dikunjungi.
2. Ambil simpul paling depan, tampilkan.
3. Masukkan semua tetangganya yang belum dikunjungi ke belakang antrian, dengan level = level induk + 1.
4. Ulangi sampai antrian kosong.

Hasil BFS dari W01 (Alun-Alun Tugu): level 0 berisi 1 simpul, level 1 berisi 8 simpul, level 2 berisi 5 simpul, level 3 berisi 3 simpul, level 4 berisi 2 simpul, dan level 5 berisi 1 simpul (Batu Night Spectacular). Totalnya 20 destinasi.

### 1.3 DFS (Depth-First Search)

DFS menelusuri **sedalam mungkin** terlebih dahulu menggunakan **rekursi**. Dari satu simpul, program langsung masuk ke tetangga pertama yang belum dikunjungi, terus sampai buntu, lalu mundur (backtrack) dan mencoba tetangga berikutnya. Tampilan menjorok pada output menunjukkan kedalaman rekursi.

Perbedaan dengan BFS: BFS menyebar per level, DFS menukik dalam. Keduanya memiliki kompleksitas O(V + E).

### 1.4 Dijkstra (jalur terpendek)

Dijkstra mencari jalur dengan total jarak terkecil dari satu destinasi asal ke destinasi tujuan. Program memakai tiga array:

| Array | Fungsi |
|---|---|
| `jarak[]` | Jarak terbaik sementara dari asal ke tiap simpul |
| `sebelum[]` | Simpul sebelumnya pada jalur terbaik (untuk menyusun jalur) |
| `selesai[]` | Penanda simpul yang jaraknya sudah final |

Langkah:
1. Jarak asal = 0, simpul lain = tak hingga.
2. Pilih simpul yang belum selesai dengan jarak terkecil, lalu kunci (final).
3. Untuk tiap tetangganya, jika lewat simpul ini lebih pendek, perbarui `jarak[]` dan `sebelum[]`.
4. Ulangi sampai tujuan terkunci.
5. Susun jalur mundur dari tujuan memakai `sebelum[]`.

Versi ini memakai pencarian array biasa tanpa PriorityQueue, sehingga kompleksitasnya O(V²) dan lebih mudah dijelaskan. Dijkstra tidak bisa dipakai untuk bobot negatif.

---

## 2. Huffman Coding

### 2.1 Konsep

Huffman Coding adalah teknik kompresi tanpa kehilangan data. Karakter yang sering muncul diberi kode bit **pendek**, sedangkan karakter yang jarang muncul diberi kode bit **panjang**, sehingga total bit lebih sedikit dibanding 8 bit per karakter (ASCII).

### 2.2 Langkah dalam program

| No | Proses | Penjelasan |
|---|---|---|
| 1 | Hitung frekuensi | Hitung kemunculan tiap karakter pada teks |
| 2 | Bangun pohon | Gabungkan dua node berfrekuensi terkecil menjadi satu node baru, ulangi sampai tersisa satu akar |
| 3 | Buat kode | Telusuri pohon dari akar: ke kiri = `0`, ke kanan = `1`, sampai daun |
| 4 | Encoding | Ganti tiap karakter dengan kodenya |
| 5 | Bandingkan ukuran | Bit asli (8 bit per karakter) dibanding bit hasil Huffman |
| 6 | Decoding | Telusuri pohon sesuai bit, tiap sampai daun tulis karakternya, lalu kembali ke akar |

Kode Huffman bersifat **bebas awalan (prefix-free)**: karena semua karakter berada di daun, tidak ada kode yang menjadi awal kode lain, sehingga decoding tidak ambigu.

### 2.3 Contoh kecil: teks `aabbbc`

| Karakter | Frekuensi | Kode |
|---|---|---|
| b | 3 | `0` |
| c | 1 | `10` |
| a | 2 | `11` |

- Langkah 1: c (1) + a (2) menjadi node (3).
- Langkah 2: b (3) + node (3) menjadi akar (6).
- Hasil encoding: `111100010` (9 bit), dibanding 48 bit tanpa kompresi, hemat 81,25%.

### 2.4 Hasil pada data program

Teks yang dikompresi adalah gabungan nama seluruh destinasi (341 karakter, 41 jenis karakter).

| Keterangan | Nilai |
|---|---|
| Sebelum (8 bit per karakter) | 2.728 bit |
| Sesudah (Huffman) | 1.548 bit |
| Penghematan | 1.180 bit (43,26%) |
| Rata-rata panjang kode | 4,54 bit per karakter |
| Verifikasi decoding | Cocok dengan teks asli |

Karakter paling sering adalah spasi (48 kali) dengan kode terpendek `110` (3 bit). Karakter yang muncul sekali, seperti `N`, mendapat kode 8 bit.

---

## 3. Pengujian

| No | Menu | Input | Proses | Output |
|---|---|---|---|---|
| 1 | Graph, adjacency list | Menu 6, pilihan 1 | Menampilkan tetangga dan jarak tiap simpul | Daftar 20 simpul beserta tetangganya |
| 2 | Graph, BFS | Menu 6, pilihan 2, kode `W01` | Penelusuran per level dengan antrian | 20 destinasi terurut per level (level 0 sampai 5) |
| 3 | Graph, DFS | Menu 6, pilihan 3, kode `W01` | Penelusuran sedalam mungkin dengan rekursi | 20 destinasi dengan tampilan menjorok |
| 4 | Graph, Dijkstra | Menu 6, pilihan 4, asal `W01`, tujuan `W16` | Mengunci simpul terdekat dan memperbarui jarak | Jalur W01, W06, W17, W16 dengan total 41 km |
| 5 | Graph, Dijkstra | Menu 6, pilihan 4, asal `W01`, tujuan `W19` | Sama seperti di atas | Jalur W01, W18, W19 dengan total 97 km |
| 6 | Huffman, teks program | Menu 7, pilihan 1 | Frekuensi, pohon, kode, encoding, decoding | 2.728 bit menjadi 1.548 bit, verifikasi cocok |
| 7 | Huffman, teks sendiri | Menu 7, pilihan 2, teks `aabbbc` | Sama seperti di atas | Encoding `111100010`, 48 bit menjadi 9 bit |
| 8 | Input salah | Menu 6, kode `W99` | Validasi kode | Pesan "Kode tidak ditemukan", diminta mengulang |

### Screenshot

> Tempel screenshot hasil pengujian nomor 1 sampai 8 di sini.

---

## 4. Kesimpulan bagian ini

Graph dengan adjacency list cocok untuk memodelkan jarak antar destinasi wisata. BFS dan DFS menunjukkan dua cara menelusuri graph, sedangkan Dijkstra memberikan rute terpendek, misalnya 41 km dari Alun-Alun Tugu ke Coban Rondo lewat Candi Singosari dan Kebun Teh Wonosari. Huffman Coding berhasil mengompres teks nama destinasi sebesar 43,26% dan hasilnya terbukti dapat dikembalikan utuh lewat proses decoding.
