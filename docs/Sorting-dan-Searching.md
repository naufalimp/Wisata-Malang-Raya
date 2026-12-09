# Sorting dan Searching

**Proyek:** Sistem Pemandu Wisata Malang Raya

**File kode:** `SortingUtil.java`, `SearchUtil.java` (didukung oleh `Destinasi.java`, `DataDummy.java`, dan `Main.java`)

---

## 1. Sorting

### 1.1 Ketentuan

Algoritma pengurutan **ditulis sendiri**, tanpa `Arrays.sort`, `Collections.sort`, maupun fungsi sorting bawaan lainnya. Program menyediakan empat algoritma: Bubble Sort, Selection Sort, Insertion Sort, dan Merge Sort.

Pada menu, pengguna memilih:
1. **Algoritma** (Bubble, Selection, Insertion, atau Merge).
2. **Kriteria**: nama, harga tiket, rating, durasi, atau kode.
3. **Urutan**: ascending atau descending.

Program menampilkan tabel **sebelum** dan **sesudah** pengurutan, serta jumlah perbandingan yang dilakukan.

### 1.2 Fungsi pembanding `bandingkan()`

Semua algoritma memakai satu fungsi pembanding yang sama, sehingga kriteria dan arah urutan cukup diatur di satu tempat.

```java
private static int bandingkan(Destinasi a, Destinasi b, int kriteria, boolean asc) {
    perbandingan++;
    int hasil;
    switch (kriteria) {
        case NAMA:   hasil = a.getNama().compareToIgnoreCase(b.getNama()); break;
        case HARGA:  hasil = Integer.compare(a.getHarga(), b.getHarga()); break;
        case RATING: hasil = Double.compare(a.getRating(), b.getRating()); break;
        ...
    }
    return asc ? hasil : -hasil;   // descending = hasil dibalik
}
```

- Hasil **negatif** berarti `a` harus berada di depan `b`, hasil **positif** berarti `a` di belakang `b`.
- Untuk descending, hasil dibalik (`-hasil`).
- Variabel `perbandingan` bertambah setiap fungsi dipanggil, sehingga dapat dipakai untuk membandingkan efisiensi algoritma.
- Konstanta kriteria: `NAMA = 1`, `HARGA = 2`, `RATING = 3`, `DURASI = 4`, `KODE = 5`, dan `SELESAI = 6` (jam selesai, dipakai oleh Greedy).
- Metode `compareToIgnoreCase()` hanya dipakai untuk membandingkan dua teks. Proses pengurutannya tetap ditulis sendiri.

Metode `salin()` menyalin array terlebih dahulu, sehingga **data asli tidak berubah** dan tampilan sebelum dan sesudah dapat dibandingkan.

### 1.3 Bubble Sort

Membandingkan dua elemen yang bersebelahan dan menukarnya jika urutannya salah. Pengulangan diulang sampai tidak ada lagi pertukaran.

```java
for (int i = 0; i < n - 1; i++) {
    boolean adaTukar = false;
    for (int j = 0; j < n - 1 - i; j++) {
        if (bandingkan(a[j], a[j + 1], kriteria, asc) > 0) {
            tukar(a, j, j + 1);
            adaTukar = true;
        }
    }
    if (!adaTukar) break;   // sudah terurut, berhenti lebih awal
}
```

Setiap putaran luar menempatkan satu elemen pada posisi akhirnya, sehingga batas putaran dalam (`n - 1 - i`) makin kecil. Jika satu putaran penuh tidak menukar apa pun, data sudah terurut dan proses berhenti lebih awal.

### 1.4 Selection Sort

Mencari elemen terkecil (sesuai kriteria) dari bagian yang belum terurut, lalu menukarnya ke posisi paling depan bagian tersebut.

```java
for (int i = 0; i < n - 1; i++) {
    int idxTerkecil = i;
    for (int j = i + 1; j < n; j++) {
        if (bandingkan(a[j], a[idxTerkecil], kriteria, asc) < 0) idxTerkecil = j;
    }
    if (idxTerkecil != i) tukar(a, i, idxTerkecil);
}
```

Jumlah perbandingannya selalu sama, berapa pun susunan datanya: `n(n-1)/2`, atau 190 untuk 20 data.

### 1.5 Insertion Sort

Mengambil satu elemen pada satu waktu, lalu menyisipkannya ke posisi yang tepat di bagian kiri yang sudah terurut dengan menggeser elemen yang lebih besar ke kanan.

```java
for (int i = 1; i < a.length; i++) {
    Destinasi kunci = a[i];
    int j = i - 1;
    while (j >= 0 && bandingkan(a[j], kunci, kriteria, asc) > 0) {
        a[j + 1] = a[j];   // geser ke kanan
        j--;
    }
    a[j + 1] = kunci;
}
```

Algoritma ini efisien pada data yang hampir terurut. Insertion Sort juga dipakai oleh Greedy untuk mengurutkan kandidat berdasarkan jam selesai.

### 1.6 Merge Sort

Membagi array menjadi dua bagian, mengurutkan masing-masing secara rekursif, lalu menggabungkan dua bagian yang sudah terurut.

```java
int tengah = (kiri + kanan) / 2;
mergeSortRek(a, tmp, kiri, tengah, kriteria, asc);        // urutkan bagian kiri
mergeSortRek(a, tmp, tengah + 1, kanan, kriteria, asc);   // urutkan bagian kanan
// penggabungan: ambil yang lebih kecil dari kedua bagian
if (bandingkan(a[i], a[j], kriteria, asc) <= 0) tmp[k++] = a[i++];
else tmp[k++] = a[j++];
```

Merge Sort memerlukan array sementara (`tmp`) untuk proses penggabungan. Merge Sort dipakai juga oleh Binary Search (untuk mengurutkan data yang belum terurut) dan oleh pembentukan BST seimbang.

### 1.7 Perbandingan algoritma

| Algoritma | Terbaik | Rata-rata dan terburuk | Memori tambahan | Stabil |
|---|---|---|---|---|
| Bubble Sort | O(n) (dengan penanda `adaTukar`) | O(n²) | O(1) | Ya |
| Selection Sort | O(n²) | O(n²) | O(1) | Tidak |
| Insertion Sort | O(n) | O(n²) | O(1) | Ya |
| Merge Sort | O(n log n) | O(n log n) | O(n) | Ya |

*Stabil* artinya dua data dengan nilai kriteria sama tetap berada pada urutan semula.

### 1.8 Hasil nyata pada 20 data

Jumlah perbandingan yang dihitung program pada data yang sama:

| Algoritma | Kriteria Nama (ascending) | Kriteria Harga (descending) |
|---|---|---|
| Bubble Sort | 184 | 154 |
| Selection Sort | 190 | 190 |
| Insertion Sort | 105 | 124 |
| Merge Sort | 68 | 62 |

Merge Sort memakai perbandingan paling sedikit. Jumlah perbandingan Bubble dan Insertion Sort bergantung pada susunan awal data, sedangkan Selection Sort selalu 190.

**Contoh stabilitas** (kriteria Harga, descending). Beberapa destinasi memiliki harga sama:

| Harga tiket | Urutan data awal | Bubble, Insertion, Merge (stabil) | Selection (tidak stabil) |
|---|---|---|---|
| Rp 5.000 | W03, W04, W06 | W03, W04, W06 | W03, **W06, W04** |
| Rp 0 | W01, W02, W12 | W01, W02, W12 | **W12, W01, W02** |

Pada Selection Sort, proses penukaran memindahkan elemen jauh-jauh sehingga urutan awal dua data bernilai sama bisa terbalik.

---

## 2. Searching

### 2.1 Sequential Search

Memeriksa data **satu per satu** dari awal sampai akhir. Pada program ini pencarian dilakukan berdasarkan **nama atau sebagian nama** dan tidak membedakan huruf besar dan kecil.

```java
String kunci = kataKunci.toLowerCase();
for (int i = 0; i < data.length; i++) {
    if (data[i].getNama().toLowerCase().contains(kunci)) {
        // tampilkan: ditemukan di indeks i
    }
}
```

Pencarian memeriksa **seluruh** data (tidak berhenti pada hasil pertama) sehingga semua hasil yang cocok ditampilkan, lalu program mencetak jumlah data yang diperiksa. Kompleksitasnya O(n). Keuntungannya, data tidak perlu terurut.

### 2.2 Binary Search

Mencari dengan cara membagi dua rentang data. Pada setiap langkah, program membandingkan kunci dengan data di tengah:
- Jika sama, data ditemukan.
- Jika kunci lebih kecil, pencarian dilanjutkan ke bagian kiri (`kanan = tengah - 1`).
- Jika kunci lebih besar, pencarian dilanjutkan ke bagian kanan (`kiri = tengah + 1`).

Syarat Binary Search adalah **data harus terurut**. Program memastikannya secara otomatis:

```java
Destinasi[] a = SortingUtil.salin(data);          // bekerja pada salinan
if (sudahUrut(a, kriteria)) {
    System.out.println("[Cek] Data sudah terurut ...");
} else {
    System.out.println("[Cek] Data BELUM terurut ... diurutkan otomatis dengan Merge Sort.");
    SortingUtil.mergeSort(a, kriteria, true);
}
```

Pencarian dapat dilakukan berdasarkan **kode** (misalnya `W10`) atau **nama lengkap** (harus sama persis, tanpa membedakan huruf besar dan kecil). Setiap langkah (kiri, kanan, tengah, dan nilai tengah) ditampilkan.

Kompleksitas pencarian O(log n). Untuk 20 data, paling banyak 5 langkah. Jika data belum terurut, ada tambahan biaya pengurutan O(n log n) setiap kali pencarian dilakukan.

**Catatan indeks:** indeks yang ditampilkan adalah indeks pada data yang sudah terurut. Pada pencarian nama `Selecta`, indeksnya 18, sedangkan pada data awal (`W15`) indeksnya 14.

### 2.3 Perbandingan

| | Sequential Search | Binary Search |
|---|---|---|
| Syarat data | Tidak harus terurut | Harus terurut |
| Kompleksitas | O(n) | O(log n) |
| Pencarian sebagian nama | Bisa | Tidak (harus sama persis) |
| Langkah untuk 20 data | Selalu memeriksa 20 data | Paling banyak 5 langkah |

---

## 3. Hubungan dengan fitur lain

| Digunakan oleh | Algoritma sorting | Tujuan |
|---|---|---|
| Binary Search (`SearchUtil`) | Merge Sort | Mengurutkan data yang belum terurut sebelum pencarian |
| Greedy (`GreedyUtil`) | Insertion Sort (kriteria jam selesai) | Mengurutkan kandidat destinasi berdasarkan jam selesai paling awal |
| BST seimbang (`Main`) | Merge Sort (kriteria nama) | Mengurutkan nama sebelum memasukkan dari nilai tengah |

---

## 4. Pengujian

| No | Menu | Input | Proses | Output |
|---|---|---|---|---|
| 1 | Sorting, Bubble Sort | Menu 2, algoritma 1, kriteria 2 (harga), urutan 2 (descending) | Menukar elemen bersebelahan yang salah urutan | Data terurut dari harga tertinggi: pertama W09 Jatim Park 2, terakhir W12 Alun-Alun Kota Batu; 154 perbandingan |
| 2 | Sorting, Selection Sort | Menu 2, algoritma 2, kriteria 3 (rating), urutan 2 (descending) | Memilih elemen terbaik lalu menaruhnya di depan | Pertama W19 Pantai Tiga Warna (4,7), terakhir W07 Taman Rekreasi Sengkaling; 190 perbandingan |
| 3 | Sorting, Insertion Sort | Menu 2, algoritma 3, kriteria 1 (nama), urutan 1 (ascending) | Menyisipkan elemen ke posisi yang tepat | Pertama W12 Alun-Alun Kota Batu, terakhir W07 Taman Rekreasi Sengkaling; 105 perbandingan |
| 4 | Sorting, Merge Sort | Menu 2, algoritma 4, kriteria 4 (durasi), urutan 1 (ascending) | Membagi, mengurutkan, dan menggabungkan | Pertama W01 Alun-Alun Tugu (60 menit), terakhir W09 Jatim Park 2 (240 menit); 63 perbandingan |
| 5 | Sequential Search | Menu 3, pilihan 1, kata kunci `coban` | Memeriksa 20 data satu per satu | 2 hasil: W16 Coban Rondo (indeks 15) dan W20 Coban Pelangi (indeks 19) |
| 6 | Sequential Search | Menu 3, pilihan 1, kata kunci `xyz` | Memeriksa 20 data satu per satu | Pesan "Data TIDAK ditemukan." setelah memeriksa 20 data |
| 7 | Binary Search kode | Menu 3, pilihan 2, kode `W10` | Mengecek data sudah terurut, lalu membagi dua | Data sudah terurut, ditemukan di indeks 9 setelah 1 langkah: Museum Angkut |
| 8 | Binary Search nama | Menu 3, pilihan 3, nama `Selecta` | Data belum terurut, diurutkan dengan Merge Sort, lalu membagi dua | Ditemukan di indeks 18 setelah 4 langkah: W15 Selecta |
| 9 | Binary Search kode | Menu 3, pilihan 2, kode `W99` | Membagi dua sampai rentang habis | Pesan "TIDAK ditemukan" setelah 5 langkah |

---

## 5. Kesimpulan bagian ini

Empat algoritma sorting yang ditulis sendiri bekerja dengan fungsi pembanding yang sama sehingga kriteria dan arah urutan mudah diubah. Pada 20 data, Merge Sort memerlukan perbandingan paling sedikit (68 untuk nama), sedangkan Selection Sort selalu 190. Sequential Search cocok untuk pencarian sebagian nama pada data yang belum terurut, sedangkan Binary Search jauh lebih cepat (paling banyak 5 langkah untuk 20 data) tetapi mensyaratkan data terurut, yang dijamin program dengan mengecek dan mengurutkan data secara otomatis.
