/**
 * Binary Search Tree (BST) untuk data destinasi.
 * Kunci pohon = NAMA destinasi (urut abjad).
 * Aturan: anak kiri < induk < anak kanan.
 */
public class BST {

    /** Node pohon: menyimpan satu destinasi + penunjuk anak kiri dan kanan. */
    private static class NodeBST {
        Destinasi data;
        NodeBST kiri, kanan;
        NodeBST(Destinasi data) { this.data = data; }
    }

    private NodeBST root;
    private int jumlah = 0;
    private int urut = 0; // penomoran saat traversal

    public void kosongkan() { root = null; jumlah = 0; }
    public int getJumlah() { return jumlah; }

    // ---------------- INSERT ----------------
    public void insert(Destinasi d) {
        root = insertRek(root, d);
    }

    private NodeBST insertRek(NodeBST n, Destinasi d) {
        if (n == null) { jumlah++; return new NodeBST(d); }
        int c = d.getNama().compareToIgnoreCase(n.data.getNama());
        if (c < 0) n.kiri = insertRek(n.kiri, d);
        else if (c > 0) n.kanan = insertRek(n.kanan, d);
        // c == 0 berarti nama sama (duplikat) -> diabaikan
        return n;
    }

    // ---------------- SEARCH ----------------
    /** Cari berdasarkan nama sambil menampilkan jalur pencarian dari root. */
    public Destinasi search(String nama) {
        NodeBST cur = root;
        int langkah = 0;
        while (cur != null) {
            langkah++;
            int c = nama.compareToIgnoreCase(cur.data.getNama());
            String arah = (c == 0) ? "SAMA -> DITEMUKAN" : (c < 0 ? "lebih kecil -> ke KIRI" : "lebih besar -> ke KANAN");
            System.out.println("Langkah " + langkah + ": bandingkan dengan \"" + cur.data.getNama() + "\" -> " + arah);
            if (c == 0) return cur.data;
            cur = (c < 0) ? cur.kiri : cur.kanan;
        }
        System.out.println("Sampai ujung pohon (null) -> TIDAK ditemukan.");
        return null;
    }

    /** Cari node secara diam-diam (tanpa cetak), dipakai oleh predecessor/successor. */
    private NodeBST cariNode(String nama) {
        NodeBST cur = root;
        while (cur != null) {
            int c = nama.compareToIgnoreCase(cur.data.getNama());
            if (c == 0) return cur;
            cur = (c < 0) ? cur.kiri : cur.kanan;
        }
        return null;
    }

    public boolean ada(String nama) { return cariNode(nama) != null; }

    // ---------------- TRAVERSAL ----------------
    public void inorder() { urut = 0; inorderRek(root); }
    private void inorderRek(NodeBST n) {          // kiri - akar - kanan (hasilnya terurut abjad)
        if (n == null) return;
        inorderRek(n.kiri);
        System.out.println(String.format("%2d. %s | %s", ++urut, n.data.getKode(), n.data.getNama()));
        inorderRek(n.kanan);
    }

    public void preorder() { urut = 0; preorderRek(root); }
    private void preorderRek(NodeBST n) {         // akar - kiri - kanan
        if (n == null) return;
        System.out.println(String.format("%2d. %s | %s", ++urut, n.data.getKode(), n.data.getNama()));
        preorderRek(n.kiri);
        preorderRek(n.kanan);
    }

    public void postorder() { urut = 0; postorderRek(root); }
    private void postorderRek(NodeBST n) {        // kiri - kanan - akar
        if (n == null) return;
        postorderRek(n.kiri);
        postorderRek(n.kanan);
        System.out.println(String.format("%2d. %s | %s", ++urut, n.data.getKode(), n.data.getNama()));
    }

    // ---------------- PREDECESSOR & SUCCESSOR ----------------
    /**
     * Predecessor = data tepat SEBELUM nama tersebut pada urutan inorder.
     * Jika punya anak kiri -> ambil yang paling kanan di subpohon kiri.
     * Jika tidak -> leluhur terakhir yang kita lewati dengan belok KANAN.
     */
    public Destinasi predecessor(String nama) {
        NodeBST cur = root, pred = null;
        while (cur != null) {
            int c = nama.compareToIgnoreCase(cur.data.getNama());
            if (c > 0) { pred = cur; cur = cur.kanan; }
            else if (c < 0) { cur = cur.kiri; }
            else {
                if (cur.kiri != null) {
                    NodeBST t = cur.kiri;
                    while (t.kanan != null) t = t.kanan;
                    pred = t;
                }
                break;
            }
        }
        return (pred == null) ? null : pred.data;
    }

    /**
     * Successor = data tepat SESUDAH nama tersebut pada urutan inorder.
     * Jika punya anak kanan -> ambil yang paling kiri di subpohon kanan.
     * Jika tidak -> leluhur terakhir yang kita lewati dengan belok KIRI.
     */
    public Destinasi successor(String nama) {
        NodeBST cur = root, succ = null;
        while (cur != null) {
            int c = nama.compareToIgnoreCase(cur.data.getNama());
            if (c < 0) { succ = cur; cur = cur.kiri; }
            else if (c > 0) { cur = cur.kanan; }
            else {
                if (cur.kanan != null) {
                    NodeBST t = cur.kanan;
                    while (t.kiri != null) t = t.kiri;
                    succ = t;
                }
                break;
            }
        }
        return (succ == null) ? null : succ.data;
    }

    // ---------------- TAMPILAN STRUKTUR POHON ----------------
    /**
     * Tampilan visual: pohon "diputar" ke kiri 90 derajat.
     * Makin menjorok ke kanan = makin dalam. Anak kanan di ATAS, anak kiri di BAWAH induknya.
     */
    public void tampilVisual() {
        if (root == null) { System.out.println("(pohon kosong)"); return; }
        visualRek(root, 0, "ROOT");
    }

    private void visualRek(NodeBST n, int level, String label) {
        if (n == null) return;
        visualRek(n.kanan, level + 1, "R");
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < level; i++) sb.append("      ");
        System.out.println(sb + "[" + label + "] " + n.data.getNama());
        visualRek(n.kiri, level + 1, "L");
    }

    public int tinggi() { return tinggiRek(root); }
    private int tinggiRek(NodeBST n) {
        if (n == null) return 0;
        return 1 + Math.max(tinggiRek(n.kiri), tinggiRek(n.kanan));
    }
}
