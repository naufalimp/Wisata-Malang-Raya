import java.util.ArrayList;

/**
 * HUFFMAN CODING: kompresi teks berdasarkan frekuensi karakter.
 * Karakter yang sering muncul diberi kode bit pendek, yang jarang muncul kode panjang.
 */
public class Huffman {

    /** Node pohon Huffman. Daun menyimpan karakter, node dalam hanya menyimpan jumlah frekuensi. */
    private static class Node {
        char ch;
        int freq;
        Node kiri, kanan;
        Node(char ch, int freq) { this.ch = ch; this.freq = freq; }
        boolean daun() { return kiri == null && kanan == null; }
    }

    private Node akar;
    private int[] frek = new int[256];
    private String[] kode = new String[256];

    /** Menjalankan seluruh proses Huffman untuk satu teks. */
    public void proses(String teks) {
        // 1. Hitung frekuensi
        frek = new int[256];
        kode = new String[256];
        for (int i = 0; i < teks.length(); i++) frek[teks.charAt(i)]++;
        tampilFrekuensi();

        // 2. Bangun pohon
        bangunPohon();

        // 3. Buat kode tiap karakter dengan menelusuri pohon (kiri = 0, kanan = 1)
        buatKode(akar, "");
        tampilKode();

        // 4. Encoding
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < teks.length(); i++) sb.append(kode[teks.charAt(i)]);
        String hasilEncode = sb.toString();
        System.out.println("\n=== HASIL ENCODING ===");
        System.out.println(potong(hasilEncode, 120));

        // 5. Perbandingan ukuran
        int bitAsli = teks.length() * 8; // ASCII 8 bit per karakter
        int bitHuffman = hasilEncode.length();
        double hemat = (bitAsli - bitHuffman) * 100.0 / bitAsli;
        System.out.println("\n=== PERBANDINGAN UKURAN ===");
        System.out.println("Jumlah karakter     : " + teks.length());
        System.out.println("Sebelum (8 bit/char): " + bitAsli + " bit");
        System.out.println("Sesudah (Huffman)   : " + bitHuffman + " bit");
        System.out.println(String.format("Penghematan         : %d bit (%.2f%%)", bitAsli - bitHuffman, hemat));
        System.out.println(String.format("Rata-rata panjang   : %.2f bit/karakter", bitHuffman * 1.0 / teks.length()));

        // 6. Decoding untuk verifikasi
        String hasilDecode = decode(hasilEncode);
        System.out.println("\n=== DECODING (VERIFIKASI) ===");
        System.out.println(potong(hasilDecode, 120));
        System.out.println(hasilDecode.equals(teks)
                ? "Verifikasi: COCOK, teks hasil decode sama dengan teks asli."
                : "Verifikasi: TIDAK COCOK!");
    }

    private void tampilFrekuensi() {
        // kumpulkan karakter yang muncul lalu urutkan frekuensi terbesar dulu (bubble sort sederhana)
        ArrayList<Integer> daftar = new ArrayList<>();
        for (int i = 0; i < 256; i++) if (frek[i] > 0) daftar.add(i);
        for (int i = 0; i < daftar.size() - 1; i++) {
            for (int j = 0; j < daftar.size() - 1 - i; j++) {
                if (frek[daftar.get(j)] < frek[daftar.get(j + 1)]) {
                    int t = daftar.get(j);
                    daftar.set(j, daftar.get(j + 1));
                    daftar.set(j + 1, t);
                }
            }
        }
        System.out.println("=== TABEL FREKUENSI ===");
        System.out.println(String.format("%-10s %s", "Karakter", "Frekuensi"));
        for (int idx : daftar) {
            System.out.println(String.format("%-10s %d", namaChar((char) idx), frek[idx]));
        }
    }

    /** Membangun pohon: berulang kali gabungkan dua node berfrekuensi terkecil. */
    private void bangunPohon() {
        ArrayList<Node> daftar = new ArrayList<>();
        for (int i = 0; i < 256; i++) if (frek[i] > 0) daftar.add(new Node((char) i, frek[i]));

        System.out.println("\n=== PROSES PEMBENTUKAN POHON HUFFMAN ===");
        if (daftar.size() == 1) { // kasus khusus: hanya satu jenis karakter
            Node tunggal = daftar.get(0);
            akar = new Node('\0', tunggal.freq);
            akar.kiri = tunggal;
            System.out.println("Hanya 1 jenis karakter, kode = 0");
            return;
        }
        int langkah = 0;
        while (daftar.size() > 1) {
            Node a = ambilTerkecil(daftar);
            Node b = ambilTerkecil(daftar);
            Node gabung = new Node('\0', a.freq + b.freq);
            gabung.kiri = a;
            gabung.kanan = b;
            daftar.add(gabung);
            langkah++;
            System.out.println(String.format("Langkah %2d: %s (%d) + %s (%d) -> node (%d)",
                    langkah, labelNode(a), a.freq, labelNode(b), b.freq, gabung.freq));
        }
        akar = daftar.get(0);
    }

    /** Ambil (dan hapus) node dengan frekuensi terkecil dari daftar. */
    private Node ambilTerkecil(ArrayList<Node> daftar) {
        int idx = 0;
        for (int i = 1; i < daftar.size(); i++) {
            if (daftar.get(i).freq < daftar.get(idx).freq) idx = i;
        }
        return daftar.remove(idx);
    }

    private String labelNode(Node n) {
        return n.daun() ? namaChar(n.ch) : "[*]";
    }

    private void buatKode(Node n, String jalur) {
        if (n == null) return;
        if (n.daun()) {
            kode[n.ch] = jalur;
            return;
        }
        buatKode(n.kiri, jalur + "0");
        buatKode(n.kanan, jalur + "1");
    }

    private void tampilKode() {
        System.out.println("\n=== TABEL KODE HUFFMAN ===");
        System.out.println(String.format("%-10s %-6s %-6s %s", "Karakter", "Frek", "Panjang", "Kode"));
        for (int i = 0; i < 256; i++) {
            if (kode[i] != null) {
                System.out.println(String.format("%-10s %-6d %-7d %s", namaChar((char) i), frek[i], kode[i].length(), kode[i]));
            }
        }
    }

    /** Decoding: telusuri pohon dari akar sesuai bit; sampai daun, tulis karakternya. */
    public String decode(String bit) {
        StringBuilder sb = new StringBuilder();
        Node cur = akar;
        for (int i = 0; i < bit.length(); i++) {
            cur = (bit.charAt(i) == '0') ? cur.kiri : cur.kanan;
            if (cur.daun()) {
                sb.append(cur.ch);
                cur = akar;
            }
        }
        return sb.toString();
    }

    private String namaChar(char c) {
        return (c == ' ') ? "[spasi]" : String.valueOf(c);
    }

    private String potong(String s, int maks) {
        return (s.length() <= maks) ? s : s.substring(0, maks) + "... (" + s.length() + " total)";
    }
}
