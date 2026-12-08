import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Queue;

/**
 * Graph tidak berarah dan berbobot (bobot = jarak km) dengan ADJACENCY LIST.
 * Simpul (vertex) = destinasi, sisi (edge) = jalan penghubung.
 * Fitur: BFS, DFS, dan Dijkstra (jalur terpendek).
 */
public class Graph {
    private int n;                          // jumlah simpul
    private Destinasi[] simpul;             // data tiap simpul
    private ArrayList<int[]>[] adj;         // adj[i] = daftar {tetangga, jarak}

    @SuppressWarnings("unchecked")
    public Graph(Destinasi[] simpul) {
        this.simpul = simpul;
        this.n = simpul.length;
        adj = new ArrayList[n];
        for (int i = 0; i < n; i++) adj[i] = new ArrayList<>();
    }

    public void tambahJalan(int a, int b, int km) {
        adj[a].add(new int[] {b, km});
        adj[b].add(new int[] {a, km}); // tidak berarah: tambah dua arah
    }

    public void bangunDariData(int[][] jalan) {
        for (int i = 0; i < jalan.length; i++) {
            tambahJalan(jalan[i][0], jalan[i][1], jalan[i][2]);
        }
    }

    private String label(int i) {
        return simpul[i].getKode() + " " + simpul[i].getNama();
    }

    /** Tampilkan adjacency list. */
    public void tampilAdjacency() {
        for (int i = 0; i < n; i++) {
            StringBuilder sb = new StringBuilder();
            for (int[] e : adj[i]) {
                sb.append(simpul[e[0]].getKode()).append("(").append(e[1]).append("km) ");
            }
            System.out.println(String.format("%-4s %-28s -> %s", simpul[i].getKode(), simpul[i].getNama(), sb));
        }
    }

    /** BFS: kunjungi level demi level memakai antrian (queue). */
    public void bfs(int awal) {
        boolean[] dikunjungi = new boolean[n];
        int[] level = new int[n];
        Queue<Integer> antrian = new LinkedList<>();
        dikunjungi[awal] = true;
        antrian.add(awal);
        int no = 0;
        while (!antrian.isEmpty()) {
            int u = antrian.poll();
            System.out.println(String.format("%2d. %s (level %d)", ++no, label(u), level[u]));
            for (int[] e : adj[u]) {
                int v = e[0];
                if (!dikunjungi[v]) {
                    dikunjungi[v] = true;
                    level[v] = level[u] + 1;
                    antrian.add(v);
                }
            }
        }
    }

    /** DFS: masuk sedalam mungkin dulu (rekursif / stack implisit). */
    public void dfs(int awal) {
        boolean[] dikunjungi = new boolean[n];
        dfsRek(awal, dikunjungi, new int[] {0}, 0);
    }

    private void dfsRek(int u, boolean[] dikunjungi, int[] no, int kedalaman) {
        dikunjungi[u] = true;
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < kedalaman; i++) sb.append("  ");
        System.out.println(String.format("%2d. ", ++no[0]) + sb + label(u));
        for (int[] e : adj[u]) {
            if (!dikunjungi[e[0]]) dfsRek(e[0], dikunjungi, no, kedalaman + 1);
        }
    }

    /** DIJKSTRA: jalur terpendek dari asal ke tujuan (versi array sederhana, tanpa PriorityQueue). */
    public void dijkstra(int asal, int tujuan) {
        final int TAK_HINGGA = Integer.MAX_VALUE;
        int[] jarak = new int[n];
        int[] sebelum = new int[n];
        boolean[] selesai = new boolean[n];
        for (int i = 0; i < n; i++) { jarak[i] = TAK_HINGGA; sebelum[i] = -1; }
        jarak[asal] = 0;

        System.out.println("Proses Dijkstra (simpul yang dikunci tiap langkah):");
        for (int langkah = 1; langkah <= n; langkah++) {
            // pilih simpul belum selesai dengan jarak terkecil
            int u = -1;
            for (int i = 0; i < n; i++) {
                if (!selesai[i] && jarak[i] != TAK_HINGGA && (u == -1 || jarak[i] < jarak[u])) u = i;
            }
            if (u == -1) break;
            selesai[u] = true;
            System.out.println(String.format("  Langkah %2d: kunci %-30s jarak = %d km", langkah, label(u), jarak[u]));
            if (u == tujuan) break;
            // relaksasi tetangga
            for (int[] e : adj[u]) {
                int v = e[0];
                if (!selesai[v] && jarak[u] + e[1] < jarak[v]) {
                    jarak[v] = jarak[u] + e[1];
                    sebelum[v] = u;
                }
            }
        }

        if (jarak[tujuan] == TAK_HINGGA) {
            System.out.println("Tidak ada jalur dari " + label(asal) + " ke " + label(tujuan));
            return;
        }
        // susun jalur dengan menelusuri 'sebelum' dari tujuan mundur ke asal
        ArrayList<Integer> jalur = new ArrayList<>();
        for (int v = tujuan; v != -1; v = sebelum[v]) jalur.add(0, v);

        System.out.println("\nJalur terpendek:");
        for (int i = 0; i < jalur.size(); i++) {
            System.out.print(simpul[jalur.get(i)].getKode() + " " + simpul[jalur.get(i)].getNama());
            if (i < jalur.size() - 1) System.out.print("\n   -> ");
        }
        System.out.println("\nTotal jarak: " + jarak[tujuan] + " km");
    }
}
