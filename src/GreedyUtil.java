/**
 * GREEDY: Activity Selection untuk menyusun jadwal wisata dalam sehari.
 * Tujuan: memilih destinasi sebanyak mungkin yang slot jamnya TIDAK bentrok.
 * Strategi greedy: urutkan berdasarkan jam SELESAI paling awal, lalu pilih
 * destinasi yang jam mulainya >= jam selesai destinasi terakhir yang dipilih.
 */
public class GreedyUtil {

    public static void jadwalKunjungan(Destinasi[] data, int mulaiHari, int selesaiHari) {
        // Langkah 1: ambil kandidat yang slotnya berada di dalam rentang waktu wisatawan
        int jumlah = 0;
        Destinasi[] kandidat = new Destinasi[data.length];
        for (int i = 0; i < data.length; i++) {
            if (data[i].getJamMulai() >= mulaiHari && data[i].getJamSelesai() <= selesaiHari) {
                kandidat[jumlah++] = data[i];
            }
        }
        if (jumlah == 0) {
            System.out.println("Tidak ada destinasi yang slotnya masuk rentang "
                    + Destinasi.formatJam(mulaiHari) + " - " + Destinasi.formatJam(selesaiHari));
            return;
        }
        Destinasi[] a = new Destinasi[jumlah];
        for (int i = 0; i < jumlah; i++) a[i] = kandidat[i];

        // Langkah 2: urutkan berdasarkan jam selesai paling awal (pakai Insertion Sort buatan sendiri)
        SortingUtil.insertionSort(a, SortingUtil.SELESAI, true);

        System.out.println("Kandidat (" + jumlah + " destinasi) setelah diurutkan berdasarkan jam selesai:");
        for (int i = 0; i < a.length; i++) {
            System.out.println("  " + a[i].getKode() + " " + String.format("%-28s", a[i].getNama()) + a[i].getSlot());
        }

        // Langkah 3: proses pemilihan greedy
        System.out.println("\nProses pemilihan greedy (jam selesai terakhir awal = "
                + Destinasi.formatJam(mulaiHari) + "):");
        int jamTerakhir = mulaiHari;
        Destinasi[] terpilih = new Destinasi[jumlah];
        int n = 0;
        for (int i = 0; i < a.length; i++) {
            Destinasi d = a[i];
            if (d.getJamMulai() >= jamTerakhir) {
                System.out.println("  [PILIH ] " + d.getKode() + " " + d.getNama() + " (" + d.getSlot()
                        + ") -> mulai " + Destinasi.formatJam(d.getJamMulai()) + " >= " + Destinasi.formatJam(jamTerakhir));
                terpilih[n++] = d;
                jamTerakhir = d.getJamSelesai();
            } else {
                System.out.println("  [TOLAK ] " + d.getKode() + " " + d.getNama() + " (" + d.getSlot()
                        + ") -> mulai " + Destinasi.formatJam(d.getJamMulai()) + " < " + Destinasi.formatJam(jamTerakhir) + " (bentrok)");
            }
        }

        // Langkah 4: hasil akhir
        System.out.println("\n=== JADWAL AKHIR (" + n + " destinasi) ===");
        int totalTiket = 0, totalDurasi = 0;
        double totalRating = 0;
        for (int i = 0; i < n; i++) {
            System.out.println((i + 1) + ". " + terpilih[i].getSlot() + "  " + terpilih[i].getNama()
                    + " (" + terpilih[i].getWilayah() + ", Rp " + terpilih[i].getHarga() + ")");
            totalTiket += terpilih[i].getHarga();
            totalDurasi += terpilih[i].getDurasi();
            totalRating += terpilih[i].getRating();
        }
        System.out.println("Total tiket   : Rp " + String.format("%,d", totalTiket));
        System.out.println("Total durasi  : " + totalDurasi + " menit");
        System.out.println(String.format("Rating rata2  : %.2f", totalRating / n));
        System.out.println("Catatan: waktu perjalanan antar tempat diabaikan (asumsi sederhana).");
    }
}
