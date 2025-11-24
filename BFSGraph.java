import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;
import java.util.Scanner;

public class BFSGraph {

    // Kelas Graph
    static class Graph {
        int V;                        // jumlah node
        int[] values;                 // nilai tiap node (a1..a8)
        List<Integer>[] adj;          // adjacency list

        @SuppressWarnings("unchecked")
        Graph(int V, int[] values) {
            this.V = V;
            this.values = values;

            // Membuat array of List<Integer>
            adj = (List<Integer>[]) new List[V];
            for (int i = 0; i < V; i++) {
                adj[i] = new ArrayList<>();
            }
        }

        // Tambahkan edge tak berarah u -- v
        void addEdge(int u, int v) {
            adj[u].add(v);
            adj[v].add(u);
        }

        // Nama node untuk tampilan (misal: a1(10))
        String nodeName(int i) {
            return "a" + (i + 1) + "(" + values[i] + ")";
        }

        // Pencarian BFS dari node start untuk nilai target
        boolean bfsSearch(int start, int target) {
            boolean[] visited = new boolean[V];
            Queue<Integer> queue = new LinkedList<>();

            visited[start] = true;
            queue.add(start);

            System.out.println("Mulai BFS dari " + nodeName(start));
            System.out.println("Antrian awal: " + nodeName(start));

            while (!queue.isEmpty()) {
                int u = queue.poll();   // ambil dari depan antrian
                System.out.println("\nDequeue: " + nodeName(u));
                System.out.println("Kunjungi " + nodeName(u));

                // cek apakah nilai node ini adalah target
                if (values[u] == target) {
                    System.out.println(">> DITEMUKAN nilai " + target +
                                       " pada node " + nodeName(u));
                    return true;
                }

                // kunjungi semua tetangga yang belum dikunjungi
                for (int v : adj[u]) {
                    if (!visited[v]) {
                        visited[v] = true;
                        queue.add(v);
                        System.out.println("  Temukan tetangga " + nodeName(v) +
                                           " -> enqueue ke antrian");
                    }
                }

                // tampilkan isi antrian setelah memproses u
                if (!queue.isEmpty()) {
                    System.out.print("Isi antrian sekarang: ");
                    for (int q : queue) {
                        System.out.print(nodeName(q) + " ");
                    }
                    System.out.println();
                } else {
                    System.out.println("Antrian kosong.");
                }
            }

            System.out.println("\n>> Nilai " + target + " TIDAK ditemukan di graf.");
            return false;
        }
    }

    // MAIN PROGRAM
    public static void main(String[] args) {
        int[] values = {10, 5, 15, 3, 7, 12, 20, 17}; // nilai a1..a8

        Graph g = new Graph(8, values);

        // Tambahkan edge sesuai desain graf (sama seperti DFSGraph)
        g.addEdge(0, 1); // a1 - a2
        g.addEdge(0, 2); // a1 - a3
        g.addEdge(1, 3); // a2 - a4
        g.addEdge(1, 4); // a2 - a5
        g.addEdge(2, 5); // a3 - a6
        g.addEdge(5, 6); // a6 - a7
        g.addEdge(5, 7); // a6 - a8

        Scanner in = new Scanner(System.in);
        System.out.print("Masukkan nilai yang ingin dicari (n): ");
        int n = in.nextInt();

        g.bfsSearch(0, n); // mulai dari a1 (node index 0)

        in.close();
    }
}
