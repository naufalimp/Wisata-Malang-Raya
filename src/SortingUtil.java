/**
 * Algoritma Sorting yang ditulis sendiri (tanpa Arrays.sort / Collections.sort):
 * Bubble Sort, Selection Sort, Insertion Sort, dan Merge Sort.
 *
 * Kriteria: 1 Nama, 2 Harga, 3 Rating, 4 Durasi, 5 Kode, 6 Jam Selesai.
 */
public class SortingUtil {
    public static final int NAMA = 1, HARGA = 2, RATING = 3, DURASI = 4, KODE = 5, SELESAI = 6;

    /** Penghitung perbandingan, untuk bahan penjelasan efisiensi algoritma. */
    public static long perbandingan = 0;

    /**
     * Membandingkan dua destinasi berdasarkan kriteria.
     * Hasil negatif = a harus di depan b, positif = a di belakang b.
     * Jika descending, hasil dibalik.
     */
    private static int bandingkan(Destinasi a, Destinasi b, int kriteria, boolean asc) {
        perbandingan++;
        int hasil;
        switch (kriteria) {
            case NAMA:    hasil = a.getNama().compareToIgnoreCase(b.getNama()); break;
            case HARGA:   hasil = Integer.compare(a.getHarga(), b.getHarga()); break;
            case RATING:  hasil = Double.compare(a.getRating(), b.getRating()); break;
            case DURASI:  hasil = Integer.compare(a.getDurasi(), b.getDurasi()); break;
            case KODE:    hasil = a.getKode().compareToIgnoreCase(b.getKode()); break;
            default:      hasil = Integer.compare(a.getJamSelesai(), b.getJamSelesai());
        }
        return asc ? hasil : -hasil;
    }

    public static String namaKriteria(int k) {
        switch (k) {
            case NAMA: return "Nama";
            case HARGA: return "Harga Tiket";
            case RATING: return "Rating";
            case DURASI: return "Durasi";
            case KODE: return "Kode";
            default: return "Jam Selesai";
        }
    }

    /** Menyalin array agar data asli tidak berubah (untuk tampilan sebelum/sesudah). */
    public static Destinasi[] salin(Destinasi[] data) {
        Destinasi[] hasil = new Destinasi[data.length];
        for (int i = 0; i < data.length; i++) hasil[i] = data[i];
        return hasil;
    }

    private static void tukar(Destinasi[] a, int i, int j) {
        Destinasi temp = a[i];
        a[i] = a[j];
        a[j] = temp;
    }

    /** BUBBLE SORT: bandingkan pasangan bersebelahan, tukar jika salah urutan. */
    public static void bubbleSort(Destinasi[] a, int kriteria, boolean asc) {
        int n = a.length;
        for (int i = 0; i < n - 1; i++) {
            boolean adaTukar = false;
            for (int j = 0; j < n - 1 - i; j++) {
                if (bandingkan(a[j], a[j + 1], kriteria, asc) > 0) {
                    tukar(a, j, j + 1);
                    adaTukar = true;
                }
            }
            if (!adaTukar) break; // sudah terurut, berhenti lebih awal
        }
    }

    /** SELECTION SORT: pilih elemen terkecil (sesuai kriteria) lalu taruh di posisi depan. */
    public static void selectionSort(Destinasi[] a, int kriteria, boolean asc) {
        int n = a.length;
        for (int i = 0; i < n - 1; i++) {
            int idxTerkecil = i;
            for (int j = i + 1; j < n; j++) {
                if (bandingkan(a[j], a[idxTerkecil], kriteria, asc) < 0) {
                    idxTerkecil = j;
                }
            }
            if (idxTerkecil != i) tukar(a, i, idxTerkecil);
        }
    }

    /** INSERTION SORT: sisipkan tiap elemen ke posisi yang tepat di bagian kiri yang sudah urut. */
    public static void insertionSort(Destinasi[] a, int kriteria, boolean asc) {
        for (int i = 1; i < a.length; i++) {
            Destinasi kunci = a[i];
            int j = i - 1;
            while (j >= 0 && bandingkan(a[j], kunci, kriteria, asc) > 0) {
                a[j + 1] = a[j]; // geser ke kanan
                j--;
            }
            a[j + 1] = kunci;
        }
    }

    /** MERGE SORT: bagi dua, urutkan masing-masing (rekursif), lalu gabungkan. */
    public static void mergeSort(Destinasi[] a, int kriteria, boolean asc) {
        Destinasi[] sementara = new Destinasi[a.length];
        mergeSortRek(a, sementara, 0, a.length - 1, kriteria, asc);
    }

    private static void mergeSortRek(Destinasi[] a, Destinasi[] tmp, int kiri, int kanan,
                                     int kriteria, boolean asc) {
        if (kiri >= kanan) return;
        int tengah = (kiri + kanan) / 2;
        mergeSortRek(a, tmp, kiri, tengah, kriteria, asc);
        mergeSortRek(a, tmp, tengah + 1, kanan, kriteria, asc);

        // proses penggabungan dua bagian yang sudah urut
        int i = kiri, j = tengah + 1, k = kiri;
        while (i <= tengah && j <= kanan) {
            if (bandingkan(a[i], a[j], kriteria, asc) <= 0) tmp[k++] = a[i++];
            else tmp[k++] = a[j++];
        }
        while (i <= tengah) tmp[k++] = a[i++];
        while (j <= kanan) tmp[k++] = a[j++];
        for (int x = kiri; x <= kanan; x++) a[x] = tmp[x];
    }
}
