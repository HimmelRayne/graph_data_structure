import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Graph graph = new Graph();
        boolean running = true;

        while (running) {
            System.out.println("\n=== MENU GRAPH ===");
            System.out.println("1. Tambah Vertex");
            System.out.println("2. Hapus Vertex");
            System.out.println("3. Tambah Edge");
            System.out.println("4. Hapus Edge");
            System.out.println("5. Tampilkan Graph");
            System.out.println("6. Traversal DFS");
            System.out.println("7. Traversal BFS");
            System.out.println("8. Quit");
            System.out.print("Pilih menu (1-8): ");
            
            String pilihan = scanner.nextLine();
            
            switch (pilihan) {
                case "1":
                    System.out.print("Masukkan nama vertex baru: ");,
                    graph.tambahVertex(scanner.nextLine());
                    break;
                case "2":
                    System.out.print("Masukkan nama vertex yang akan dihapus: ");
                    graph.hapusVertex(scanner.nextLine());
                    break;
                case "3":
                    System.out.print("Masukkan vertex asal: ");
                    String v1 = scanner.nextLine();
                    System.out.print("Masukkan vertex tujuan: ");
                    String v2 = scanner.nextLine();
                    graph.tambahEdge(v1, v2);
                    break;
                case "4":
                    System.out.print("Masukkan vertex asal: ");
                    String e1 = scanner.nextLine();
                    System.out.print("Masukkan vertex tujuan: ");
                    String e2 = scanner.nextLine();
                    graph.hapusEdge(e1, e2);
                    break;
                case "5":
                    graph.tampilkanGraph();
                    break;
                case "6":
                    System.out.print("Masukkan vertex awal untuk DFS: ");
                    graph.dfs(scanner.nextLine());
                    break;
                case "7":
                    System.out.print("Masukkan vertex awal untuk BFS: ");
                    graph.bfs(scanner.nextLine());
                    break;
                case "8":
                    System.out.println("Terima kasih telah menggunakan program Graph ini. Sampai jumpa!");
                    running = false;
                    break;
                default:
                    System.out.println("Pilihan tidak valid. Silakan coba lagi.");
            }
        }
        scanner.close();
    }
}

class Graph {
    private Map<String, List<String>> adjList;

    public Graph() {
        // Inisialisasi HashMap untuk graph undirected
        adjList = new HashMap<>();
    }

    public void tambahVertex(String vertex) {
        if (adjList.containsKey(vertex)) {
            System.out.println("Vertex " + vertex + " sudah ada.");
            return;
        }
        adjList.put(vertex, new ArrayList<>());
        System.out.println("Vertex " + vertex + " berhasil ditambahkan.");
    }

    public void hapusVertex(String vertex) {
        if (!adjList.containsKey(vertex)) {
            System.out.println("Vertex " + vertex + " tidak ditemukan.");
            return;
        }
        // Menghapus kemunculan vertex ini di list tetangganya
        for (String tetangga : adjList.get(vertex)) {
            adjList.get(tetangga).remove(vertex);
        }
        adjList.remove(vertex);
        System.out.println("Vertex " + vertex + " beserta edgenya berhasil dihapus.");
    }

    public void tambahEdge(String v1, String v2) {
        if (!adjList.containsKey(v1) || !adjList.containsKey(v2)) {
            System.out.println("Salah satu atau kedua vertex tidak ditemukan.");
            return;
        }
        if (adjList.get(v1).contains(v2)) {
            System.out.println("Edge antara " + v1 + " dan " + v2 + " sudah ada.");
            return;
        }
        // Graph undirected membutuhkan referensi silang
        adjList.get(v1).add(v2);
        adjList.get(v2).add(v1);
        System.out.println("Edge antara " + v1 + " dan " + v2 + " berhasil ditambahkan.");
    }

    public void hapusEdge(String v1, String v2) {
        if (!adjList.containsKey(v1) || !adjList.containsKey(v2)) {
            System.out.println("Salah satu atau kedua vertex tidak ditemukan.");
            return;
        }
        if (!adjList.get(v1).contains(v2)) {
            System.out.println("Edge antara " + v1 + " dan " + v2 + " tidak ditemukan.");
            return;
        }
        adjList.get(v1).remove(v2);
        adjList.get(v2).remove(v1);
        System.out.println("Edge antara " + v1 + " dan " + v2 + " berhasil dihapus.");
    }

    public void tampilkanGraph() {
        if (adjList.isEmpty()) {
            System.out.println("Graph masih kosong.");
            return;
        }
        System.out.println("\nAdjacency List:");
        for (Map.Entry<String, List<String>> entry : adjList.entrySet()) {
            System.out.println(entry.getKey() + " -> " + entry.getValue());
        }
    }

    public void dfs(String start) {
        if (!adjList.containsKey(start)) {
            System.out.println("Vertex " + start + " tidak ditemukan.");
            return;
        }
        
        Set<String> visited = new HashSet<>();
        Stack<String> stack = new Stack<>();
        List<String> hasil = new ArrayList<>();

        stack.push(start);

        while (!stack.isEmpty()) {
            String vertex = stack.pop();
            if (!visited.contains(vertex)) {
                visited.add(vertex);
                hasil.add(vertex);
                
                List<String> tetangga = adjList.get(vertex);
                // Iterasi terbalik agar urutan sesuai
                for (int i = tetangga.size() - 1; i >= 0; i--) {
                    if (!visited.contains(tetangga.get(i))) {
                        stack.push(tetangga.get(i));
                    }
                }
            }
        }
        System.out.println("Traversal DFS: " + String.join(" -> ", hasil));
    }

    public void bfs(String start) {
        if (!adjList.containsKey(start)) {
            System.out.println("Vertex " + start + " tidak ditemukan.");
            return;
        }
        
        Set<String> visited = new HashSet<>();
        Queue<String> queue = new LinkedList<>();
        List<String> hasil = new ArrayList<>();

        visited.add(start);
        queue.add(start);

        while (!queue.isEmpty()) {
            String vertex = queue.poll();
            hasil.add(vertex);

            for (String tetangga : adjList.get(vertex)) {
                if (!visited.contains(tetangga)) {
                    visited.add(tetangga);
                    queue.add(tetangga);
                }
            }
        }
        System.out.println("Traversal BFS: " + String.join(" -> ", hasil));
    }
}