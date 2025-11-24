import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class DFSGraph {

    // Kelas Graph
    static class Graph {
        int V;                        // jumlah node
        int[] values;                 // nilai tiap node (a1..a8)
        List<Integer>[] adj;          // adjacency list
        boolean[] visited;            // penanda node sudah dikunjungi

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

        // Tambahkan edge tak berarah
        void addEdge(int u, int v) {
            adj[u].add(v);
            adj[v].add(u);
        }

        // Nama node untuk tampilan
        String nodeName(int i) {
            return "a" + (i + 1) + "(" + values[i] + ")";
        }

        // Mulai DFS search
        boolean dfsSearch(int start, int target) {
            visited = new boolean[V];

            System.out.println("Mulai DFS dari " + nodeName(start));
            boolean found = dfs(start, target);

            if (!found) {
                System.out.println(">> Nilai " + target + " TIDAK ditemukan.");
            }

            return found;
        }

        // DFS rekursif
        boolean dfs(int u, int target) {
            visited[u] = true;

            System.out.println("Kunjungi " + nodeName(u));

            // Cek apakah node ini adalah target
            if (values[u] == target) {
                System.out.println(">> DITEMUKAN nilai " + target + " pada node " + nodeName(u));
                return true;
            }

            // Kunjungi tetangga yang belum di-visit
            for (int v : adj[u]) {
                if (!visited[v]) {
                    System.out.println("  Turun ke " + nodeName(v));
                    if (dfs(v, target)) {
                        return true;
                    }
                    System.out.println("  Kembali ke " + nodeName(u));
                }
            }

            return false;
        }
    }

    // MAIN PROGRAM
    public static void main(String[] args) {

        int[] values = {10, 5, 15, 3, 7, 12, 20, 17}; // nilai a1..a8
        Graph g = new Graph(8, values);

        // Tambahkan edge sesuai desain graf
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

        g.dfsSearch(0, n); // Mulai dari a1 (node 0)
        
        in.close();
    }
}
