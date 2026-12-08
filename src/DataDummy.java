/**
 * Sumber data program (hardcode). Semua fitur memakai data dari class ini.
 * Catatan: harga, rating, jam, dan jarak adalah DATA DUMMY / perkiraan.
 */
public class DataDummy {

    /** 20 destinasi wisata Malang Raya. */
    public static Destinasi[] getDestinasi() {
        return new Destinasi[] {
            new Destinasi("W01", "Alun-Alun Tugu",              "Taman Kota",  "Kota Malang", 0,      4.5, 60,  "08:00", "09:00"),
            new Destinasi("W02", "Kayutangan Heritage",         "Sejarah",     "Kota Malang", 0,      4.6, 90,  "08:30", "10:00"),
            new Destinasi("W03", "Kampung Warna-Warni Jodipan", "Budaya",      "Kota Malang", 5000,   4.3, 90,  "09:00", "10:30"),
            new Destinasi("W04", "Kampung Tridi",               "Budaya",      "Kota Malang", 5000,   4.2, 60,  "10:00", "11:00"),
            new Destinasi("W05", "Museum Brawijaya",            "Sejarah",     "Kota Malang", 10000,  4.4, 60,  "09:30", "10:30"),
            new Destinasi("W06", "Candi Singosari",             "Sejarah",     "Kab. Malang", 5000,   4.4, 60,  "10:30", "11:30"),
            new Destinasi("W07", "Taman Rekreasi Sengkaling",   "Rekreasi",    "Kab. Malang", 25000,  4.1, 180, "09:00", "12:00"),
            new Destinasi("W08", "Jatim Park 1",                "Rekreasi",    "Kota Batu",   110000, 4.5, 240, "09:00", "13:00"),
            new Destinasi("W09", "Jatim Park 2",                "Rekreasi",    "Kota Batu",   150000, 4.6, 240, "10:00", "14:00"),
            new Destinasi("W10", "Museum Angkut",               "Museum",      "Kota Batu",   130000, 4.6, 150, "11:00", "13:30"),
            new Destinasi("W11", "Batu Night Spectacular",      "Rekreasi",    "Kota Batu",   50000,  4.4, 150, "17:30", "20:00"),
            new Destinasi("W12", "Alun-Alun Kota Batu",         "Taman Kota",  "Kota Batu",   0,      4.5, 60,  "16:00", "17:00"),
            new Destinasi("W13", "Predator Fun Park",           "Rekreasi",    "Kota Batu",   80000,  4.2, 120, "12:00", "14:00"),
            new Destinasi("W14", "Eco Green Park",              "Edukasi",     "Kota Batu",   75000,  4.3, 120, "13:00", "15:00"),
            new Destinasi("W15", "Selecta",                     "Taman Bunga", "Kota Batu",   50000,  4.4, 120, "14:00", "16:00"),
            new Destinasi("W16", "Coban Rondo",                 "Alam",        "Kab. Malang", 35000,  4.5, 120, "11:30", "13:30"),
            new Destinasi("W17", "Kebun Teh Wonosari",          "Alam",        "Kab. Malang", 20000,  4.3, 90,  "15:00", "16:30"),
            new Destinasi("W18", "Pantai Balekambang",          "Pantai",      "Kab. Malang", 20000,  4.5, 120, "13:00", "15:00"),
            new Destinasi("W19", "Pantai Tiga Warna",           "Pantai",      "Kab. Malang", 10000,  4.7, 150, "08:00", "10:30"),
            new Destinasi("W20", "Coban Pelangi",               "Alam",        "Kab. Malang", 25000,  4.4, 90,  "12:30", "14:00")
        };
    }

    /**
     * Jalan antar destinasi untuk Graph (tidak berarah).
     * Format: {indeks asal, indeks tujuan, jarak km}. Indeks 0 = W01, 1 = W02, dst.
     */
    public static int[][] getJalan() {
        return new int[][] {
            {0, 1, 1},   // W01 - W02
            {0, 4, 1},   // W01 - W05
            {0, 2, 3},   // W01 - W03
            {1, 2, 2},   // W02 - W03
            {1, 4, 2},   // W02 - W05
            {2, 3, 1},   // W03 - W04
            {0, 6, 10},  // W01 - W07
            {0, 5, 14},  // W01 - W06
            {5, 16, 9},  // W06 - W17
            {0, 7, 20},  // W01 - W08
            {6, 7, 9},   // W07 - W08
            {7, 8, 1},   // W08 - W09
            {8, 9, 1},   // W09 - W10
            {9, 11, 2},  // W10 - W12
            {11, 10, 1}, // W12 - W11
            {7, 12, 3},  // W08 - W13
            {12, 13, 2}, // W13 - W14
            {11, 13, 4}, // W12 - W14
            {13, 14, 5}, // W14 - W15
            {14, 11, 8}, // W15 - W12
            {14, 15, 12},// W15 - W16
            {15, 16, 18},// W16 - W17
            {0, 17, 62}, // W01 - W18
            {17, 18, 35},// W18 - W19
            {0, 19, 28}, // W01 - W20
            {19, 5, 30}  // W20 - W06
        };
    }
}
