/**
 * Model data: satu objek Destinasi = satu tempat wisata.
 * Jam disimpan dalam satuan MENIT sejak 00:00 supaya mudah dibandingkan
 * (contoh 08:30 = 510). Dipakai oleh semua fitur program.
 */
public class Destinasi {
    private String kode;
    private String nama;
    private String kategori;
    private String wilayah;
    private int harga;        // harga tiket (Rp)
    private double rating;    // 1.0 - 5.0
    private int durasi;       // lama kunjungan (menit)
    private int jamMulai;     // slot kunjungan mulai (menit)
    private int jamSelesai;   // slot kunjungan selesai (menit)

    public Destinasi(String kode, String nama, String kategori, String wilayah,
                     int harga, double rating, int durasi, String mulai, String selesai) {
        this.kode = kode;
        this.nama = nama;
        this.kategori = kategori;
        this.wilayah = wilayah;
        this.harga = harga;
        this.rating = rating;
        this.durasi = durasi;
        this.jamMulai = parseJam(mulai);
        this.jamSelesai = parseJam(selesai);
    }

    public String getKode() { return kode; }
    public String getNama() { return nama; }
    public String getKategori() { return kategori; }
    public String getWilayah() { return wilayah; }
    public int getHarga() { return harga; }
    public double getRating() { return rating; }
    public int getDurasi() { return durasi; }
    public int getJamMulai() { return jamMulai; }
    public int getJamSelesai() { return jamSelesai; }

    /** Ubah teks "HH:MM" menjadi menit. Mengembalikan -1 jika format salah. */
    public static int parseJam(String s) {
        try {
            String[] p = s.trim().split(":");
            if (p.length != 2) return -1;
            int h = Integer.parseInt(p[0]);
            int m = Integer.parseInt(p[1]);
            if (h < 0 || h > 23 || m < 0 || m > 59) return -1;
            return h * 60 + m;
        } catch (Exception e) {
            return -1;
        }
    }

    /** Ubah menit menjadi teks "HH:MM". */
    public static String formatJam(int menit) {
        return String.format("%02d:%02d", menit / 60, menit % 60);
    }

    public String getSlot() {
        return formatJam(jamMulai) + "-" + formatJam(jamSelesai);
    }

    /** Judul kolom tabel. */
    public static String header() {
        return String.format("%-4s %-30s %-14s %-12s %12s %-6s %-9s %-11s",
                "Kode", "Nama", "Kategori", "Wilayah", "Tiket (Rp)", "Rating", "Durasi", "Slot Jam");
    }

    /** Satu baris tabel. */
    @Override
    public String toString() {
        return String.format("%-4s %-30s %-14s %-12s %,12d %-6.1f %-9s %-11s",
                kode, nama, kategori, wilayah, harga, rating, durasi + " mnt", getSlot());
    }
}
