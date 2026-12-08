import java.util.Scanner;

/**
 * SISTEM PEMANDU WISATA MALANG RAYA
 * Class utama: menampilkan menu dan menghubungkan semua fitur.
 */
public class Main {
    static Scanner input = new Scanner(System.in);
    static Destinasi[] data = DataDummy.getDestinasi();
    static BST bst = new BST();
    static Graph graph;

    public static void main(String[] args) {
        // Persiapan awal: bangun graph dan BST dari data program
        graph = new Graph(data);
        graph.bangunDariData(DataDummy.getJalan());
        bangunBST(false, false);

        int pilih;
        do {
            System.out.println("\n=========================================");
            System.out.println("   SISTEM PEMANDU WISATA MALANG RAYA");
            System.out.println("=========================================");
            System.out.println("1. Tampilkan Semua Destinasi");
            System.out.println("2. Sorting Destinasi");
            System.out.println("3. Searching Destinasi");
            System.out.println("4. Binary Search Tree (BST)");
            System.out.println("5. Greedy: Jadwal Kunjungan Terbanyak");
            System.out.println("6. Graph: Peta dan Rute Antar Destinasi");
            System.out.println("7. Huffman Coding");
            System.out.println("0. Keluar");
            pilih = bacaInt("Pilih menu: ");

            switch (pilih) {
                case 1: System.out.println(); cetakTabel(data); break;
                case 2: menuSorting(); break;
                case 3: menuSearching(); break;
                case 4: menuBST(); break;
                case 5: menuGreedy(); break;
                case 6: menuGraph(); break;
                case 7: menuHuffman(); break;
                case 0: System.out.println("Terima kasih telah menggunakan program ini!"); break;
                default: System.out.println("Menu tidak tersedia!");
            }
        } while (pilih != 0);
    }

    // ===================== FUNGSI BANTU INPUT =====================
    static int bacaInt(String prompt) {
        while (true) {
            System.out.print(prompt);
            String s = input.nextLine().trim();
            try {
                return Integer.parseInt(s);
            } catch (NumberFormatException e) {
                System.out.println("Input harus berupa angka!");
            }
        }
    }

    static int bacaPilihan(String prompt, int min, int max) {
        while (true) {
            int x = bacaInt(prompt);
            if (x >= min && x <= max) return x;
            System.out.println("Pilihan harus antara " + min + " sampai " + max + "!");
        }
    }

    static String bacaTeks(String prompt) {
        while (true) {
            System.out.print(prompt);
            String s = input.nextLine().trim();
            if (!s.isEmpty()) return s;
            System.out.println("Input tidak boleh kosong!");
        }
    }

    static int bacaJam(String prompt, String bawaan) {
        while (true) {
            System.out.print(prompt + " (HH:MM, Enter = " + bawaan + "): ");
            String s = input.nextLine().trim();
            if (s.isEmpty()) s = bawaan;
            int j = Destinasi.parseJam(s);
            if (j >= 0) return j;
            System.out.println("Format jam salah! Contoh: 08:30");
        }
    }

    static void cetakTabel(Destinasi[] arr) {
        System.out.println(String.format("%-3s ", "No") + Destinasi.header());
        for (int i = 0; i < arr.length; i++) {
            System.out.println(String.format("%-3d ", i + 1) + arr[i]);
        }
    }

    static void tampilDaftarKode() {
        for (int i = 0; i < data.length; i++) {
            System.out.println("  " + data[i].getKode() + " - " + data[i].getNama());
        }
    }

    /** Minta user memasukkan kode destinasi sampai valid, mengembalikan indeksnya. */
    static int bacaIndeksKode(String prompt) {
        while (true) {
            String kode = bacaTeks(prompt);
            int idx = SearchUtil.indeksKode(data, kode);
            if (idx >= 0) return idx;
            System.out.println("Kode tidak ditemukan! Contoh: W01");
        }
    }

    // ===================== MENU 2: SORTING =====================
    static void menuSorting() {
        System.out.println("\n--- SORTING DESTINASI ---");
        System.out.println("Algoritma: 1. Bubble  2. Selection  3. Insertion  4. Merge");
        int algo = bacaPilihan("Pilih algoritma (1-4): ", 1, 4);
        System.out.println("Kriteria : 1. Nama  2. Harga Tiket  3. Rating  4. Durasi  5. Kode");
        int kriteria = bacaPilihan("Pilih kriteria (1-5): ", 1, 5);
        System.out.println("Urutan   : 1. Ascending (kecil ke besar)  2. Descending (besar ke kecil)");
        boolean asc = bacaPilihan("Pilih urutan (1-2): ", 1, 2) == 1;

        Destinasi[] hasil = SortingUtil.salin(data);
        SortingUtil.perbandingan = 0;
        String namaAlgo;
        switch (algo) {
            case 1: SortingUtil.bubbleSort(hasil, kriteria, asc); namaAlgo = "Bubble Sort"; break;
            case 2: SortingUtil.selectionSort(hasil, kriteria, asc); namaAlgo = "Selection Sort"; break;
            case 3: SortingUtil.insertionSort(hasil, kriteria, asc); namaAlgo = "Insertion Sort"; break;
            default: SortingUtil.mergeSort(hasil, kriteria, asc); namaAlgo = "Merge Sort";
        }

        System.out.println("\n=== SEBELUM SORTING (urutan data awal) ===");
        cetakTabel(data);
        System.out.println("\n=== SESUDAH SORTING: " + namaAlgo + " | " + SortingUtil.namaKriteria(kriteria)
                + " | " + (asc ? "Ascending" : "Descending") + " ===");
        cetakTabel(hasil);
        System.out.println("\nJumlah perbandingan yang dilakukan: " + SortingUtil.perbandingan);
    }

    // ===================== MENU 3: SEARCHING =====================
    static void menuSearching() {
        System.out.println("\n--- SEARCHING DESTINASI ---");
        System.out.println("1. Sequential Search (cari berdasarkan nama / sebagian nama)");
        System.out.println("2. Binary Search (cari berdasarkan kode, contoh W10)");
        System.out.println("3. Binary Search (cari berdasarkan nama lengkap)");
        int pilih = bacaPilihan("Pilih (1-3): ", 1, 3);

        if (pilih == 1) {
            String kunci = bacaTeks("Masukkan kata kunci nama: ");
            System.out.println();
            SearchUtil.sequentialSearch(data, kunci);
        } else {
            boolean pakaiKode = (pilih == 2);
            String kunci = bacaTeks(pakaiKode ? "Masukkan kode: " : "Masukkan nama lengkap: ");
            System.out.println();
            Destinasi d = SearchUtil.binarySearch(data, kunci, pakaiKode ? SortingUtil.KODE : SortingUtil.NAMA);
            if (d != null) {
                System.out.println("\n" + Destinasi.header());
                System.out.println(d);
            }
        }
    }

    // ===================== MENU 4: BST =====================
    /** Membangun ulang BST dari data program. seimbang = true -> sisipkan dari nilai tengah. */
    static void bangunBST(boolean seimbang, boolean tampilLog) {
        bst.kosongkan();
        if (!seimbang) {
            for (int i = 0; i < data.length; i++) {
                bst.insert(data[i]);
                if (tampilLog) System.out.println("Insert " + (i + 1) + ": " + data[i].getNama());
            }
        } else {
            Destinasi[] urut = SortingUtil.salin(data);
            SortingUtil.mergeSort(urut, SortingUtil.NAMA, true);
            insertTengah(urut, 0, urut.length - 1, tampilLog);
        }
    }

    static void insertTengah(Destinasi[] a, int kiri, int kanan, boolean tampilLog) {
        if (kiri > kanan) return;
        int tengah = (kiri + kanan) / 2;
        bst.insert(a[tengah]);
        if (tampilLog) System.out.println("Insert: " + a[tengah].getNama());
        insertTengah(a, kiri, tengah - 1, tampilLog);
        insertTengah(a, tengah + 1, kanan, tampilLog);
    }

    /** User boleh mengetik kode (W05) atau nama; hasilnya selalu nama. */
    static String bacaNamaAtauKode(String prompt) {
        String s = bacaTeks(prompt);
        int idx = SearchUtil.indeksKode(data, s);
        return (idx >= 0) ? data[idx].getNama() : s;
    }

    static void menuBST() {
        int pilih;
        do {
            System.out.println("\n--- BINARY SEARCH TREE (kunci: nama destinasi) ---");
            System.out.println("1. Bangun ulang BST sesuai urutan data (tampilkan proses insert)");
            System.out.println("2. Bangun ulang BST seimbang (insert dari nilai tengah)");
            System.out.println("3. Search");
            System.out.println("4. Inorder traversal (terurut abjad)");
            System.out.println("5. Preorder traversal");
            System.out.println("6. Postorder traversal");
            System.out.println("7. Predecessor");
            System.out.println("8. Successor");
            System.out.println("9. Tampilkan struktur pohon (visual)");
            System.out.println("0. Kembali ke menu utama");
            pilih = bacaPilihan("Pilih (0-9): ", 0, 9);
            System.out.println();
            switch (pilih) {
                case 1:
                    bangunBST(false, true);
                    System.out.println("Selesai. Jumlah node: " + bst.getJumlah() + ", tinggi pohon: " + bst.tinggi());
                    break;
                case 2:
                    bangunBST(true, true);
                    System.out.println("Selesai. Jumlah node: " + bst.getJumlah() + ", tinggi pohon: " + bst.tinggi());
                    break;
                case 3: {
                    String nama = bacaNamaAtauKode("Masukkan nama atau kode: ");
                    Destinasi d = bst.search(nama);
                    if (d != null) { System.out.println("\n" + Destinasi.header()); System.out.println(d); }
                    break;
                }
                case 4: System.out.println("INORDER (kiri - akar - kanan):"); bst.inorder(); break;
                case 5: System.out.println("PREORDER (akar - kiri - kanan):"); bst.preorder(); break;
                case 6: System.out.println("POSTORDER (kiri - kanan - akar):"); bst.postorder(); break;
                case 7: {
                    String nama = bacaNamaAtauKode("Masukkan nama atau kode: ");
                    if (!bst.ada(nama)) { System.out.println("Data tidak ada di BST."); break; }
                    Destinasi p = bst.predecessor(nama);
                    System.out.println(p == null ? "Tidak ada predecessor (ini data terkecil)."
                            : "Predecessor dari \"" + nama + "\" = " + p.getKode() + " | " + p.getNama());
                    break;
                }
                case 8: {
                    String nama = bacaNamaAtauKode("Masukkan nama atau kode: ");
                    if (!bst.ada(nama)) { System.out.println("Data tidak ada di BST."); break; }
                    Destinasi s = bst.successor(nama);
                    System.out.println(s == null ? "Tidak ada successor (ini data terbesar)."
                            : "Successor dari \"" + nama + "\" = " + s.getKode() + " | " + s.getNama());
                    break;
                }
                case 9:
                    System.out.println("Struktur pohon (putar kepala ke kiri: kanan di atas, kiri di bawah)");
                    System.out.println("Jumlah node: " + bst.getJumlah() + ", tinggi: " + bst.tinggi() + "\n");
                    bst.tampilVisual();
                    break;
                default: break;
            }
        } while (pilih != 0);
    }

    // ===================== MENU 5: GREEDY =====================
    static void menuGreedy() {
        System.out.println("\n--- GREEDY: JADWAL KUNJUNGAN TERBANYAK (Activity Selection) ---");
        System.out.println("Tentukan rentang waktu jalan-jalan Anda.");
        int mulai = bacaJam("Jam mulai ", "08:00");
        int selesai = bacaJam("Jam selesai", "20:00");
        if (selesai <= mulai) {
            System.out.println("Jam selesai harus lebih besar dari jam mulai!");
            return;
        }
        System.out.println();
        GreedyUtil.jadwalKunjungan(data, mulai, selesai);
    }

    // ===================== MENU 6: GRAPH =====================
    static void menuGraph() {
        int pilih;
        do {
            System.out.println("\n--- GRAPH: PETA DAN RUTE ANTAR DESTINASI ---");
            System.out.println("1. Tampilkan graph (adjacency list)");
            System.out.println("2. BFS (penelusuran per level)");
            System.out.println("3. DFS (penelusuran mendalam)");
            System.out.println("4. Dijkstra (jalur terpendek)");
            System.out.println("0. Kembali ke menu utama");
            pilih = bacaPilihan("Pilih (0-4): ", 0, 4);
            System.out.println();
            switch (pilih) {
                case 1: graph.tampilAdjacency(); break;
                case 2: {
                    tampilDaftarKode();
                    int awal = bacaIndeksKode("Kode destinasi awal: ");
                    System.out.println("\nBFS mulai dari " + data[awal].getNama() + ":");
                    graph.bfs(awal);
                    break;
                }
                case 3: {
                    tampilDaftarKode();
                    int awal = bacaIndeksKode("Kode destinasi awal: ");
                    System.out.println("\nDFS mulai dari " + data[awal].getNama() + ":");
                    graph.dfs(awal);
                    break;
                }
                case 4: {
                    tampilDaftarKode();
                    int asal = bacaIndeksKode("Kode destinasi asal  : ");
                    int tujuan = bacaIndeksKode("Kode destinasi tujuan: ");
                    System.out.println();
                    graph.dijkstra(asal, tujuan);
                    break;
                }
                default: break;
            }
        } while (pilih != 0);
    }

    // ===================== MENU 7: HUFFMAN =====================
    static void menuHuffman() {
        System.out.println("\n--- HUFFMAN CODING ---");
        System.out.println("1. Gunakan teks dari seluruh nama destinasi");
        System.out.println("2. Ketik teks sendiri");
        int pilih = bacaPilihan("Pilih (1-2): ", 1, 2);

        String teks;
        if (pilih == 1) {
            StringBuilder sb = new StringBuilder();
            for (int i = 0; i < data.length; i++) {
                if (i > 0) sb.append(" ");
                sb.append(data[i].getNama());
            }
            teks = sb.toString();
        } else {
            while (true) {
                teks = bacaTeks("Masukkan teks (karakter ASCII): ");
                boolean valid = true;
                for (int i = 0; i < teks.length(); i++) if (teks.charAt(i) > 255) valid = false;
                if (valid) break;
                System.out.println("Hanya karakter ASCII/Latin yang didukung!");
            }
        }
        System.out.println("\nTeks yang dikompresi:\n" + teks + "\n");
        new Huffman().proses(teks);
    }
}
