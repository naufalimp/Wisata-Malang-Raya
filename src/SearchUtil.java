/**
 * Algoritma Searching yang ditulis sendiri:
 * Sequential Search (berdasarkan nama) dan Binary Search (berdasarkan kode atau nama).
 */
public class SearchUtil {

    /**
     * SEQUENTIAL SEARCH: periksa data satu per satu dari awal.
     * Pencarian memakai kata kunci (sebagian nama pun cocok). Mengembalikan jumlah yang ditemukan.
     */
    public static int sequentialSearch(Destinasi[] data, String kataKunci) {
        String kunci = kataKunci.toLowerCase();
        int ditemukan = 0;
        int langkah = 0;
        System.out.println("Hasil pencarian \"" + kataKunci + "\":");
        for (int i = 0; i < data.length; i++) {
            langkah++;
            if (data[i].getNama().toLowerCase().contains(kunci)) {
                ditemukan++;
                System.out.println("  Ditemukan di indeks " + i + " -> " + data[i].getKode() + " | " + data[i].getNama());
            }
        }
        System.out.println("Jumlah data diperiksa: " + langkah);
        if (ditemukan == 0) System.out.println("Data TIDAK ditemukan.");
        return ditemukan;
    }

    /** Mengambil nilai kunci sesuai kriteria (nama atau kode). */
    private static String ambilKunci(Destinasi d, int kriteria) {
        return (kriteria == SortingUtil.NAMA) ? d.getNama() : d.getKode();
    }

    /** Cek apakah array sudah terurut ascending berdasarkan kriteria. */
    private static boolean sudahUrut(Destinasi[] a, int kriteria) {
        for (int i = 0; i < a.length - 1; i++) {
            if (ambilKunci(a[i], kriteria).compareToIgnoreCase(ambilKunci(a[i + 1], kriteria)) > 0) {
                return false;
            }
        }
        return true;
    }

    /**
     * BINARY SEARCH: syarat data harus terurut.
     * Method ini otomatis mengecek dan mengurutkan data (Merge Sort) bila belum terurut.
     * kriteria: SortingUtil.NAMA (nama harus persis) atau SortingUtil.KODE.
     */
    public static Destinasi binarySearch(Destinasi[] data, String kunci, int kriteria) {
        Destinasi[] a = SortingUtil.salin(data);
        String namaKunci = (kriteria == SortingUtil.NAMA) ? "nama" : "kode";

        if (sudahUrut(a, kriteria)) {
            System.out.println("[Cek] Data sudah terurut berdasarkan " + namaKunci + ".");
        } else {
            System.out.println("[Cek] Data BELUM terurut berdasarkan " + namaKunci
                    + " -> diurutkan otomatis dengan Merge Sort.");
            SortingUtil.mergeSort(a, kriteria, true);
        }

        int kiri = 0, kanan = a.length - 1, langkah = 0;
        while (kiri <= kanan) {
            int tengah = (kiri + kanan) / 2;
            langkah++;
            String nilaiTengah = ambilKunci(a[tengah], kriteria);
            int c = kunci.compareToIgnoreCase(nilaiTengah);
            System.out.println("Langkah " + langkah + ": kiri=" + kiri + ", kanan=" + kanan
                    + ", tengah=" + tengah + " -> " + nilaiTengah);
            if (c == 0) {
                System.out.println("DITEMUKAN pada indeks " + tengah + " (data terurut) setelah " + langkah + " langkah.");
                return a[tengah];
            } else if (c < 0) {
                kanan = tengah - 1; // cari di bagian kiri
            } else {
                kiri = tengah + 1;  // cari di bagian kanan
            }
        }
        System.out.println("Data \"" + kunci + "\" TIDAK ditemukan setelah " + langkah + " langkah.");
        return null;
    }

    /** Mencari indeks berdasarkan kode (dipakai menu Graph). Mengembalikan -1 jika tidak ada. */
    public static int indeksKode(Destinasi[] data, String kode) {
        for (int i = 0; i < data.length; i++) {
            if (data[i].getKode().equalsIgnoreCase(kode.trim())) return i;
        }
        return -1;
    }
}
