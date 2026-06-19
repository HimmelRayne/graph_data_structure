import networkx as nx
import matplotlib.pyplot as plt
from collections import deque

class Graph:
    def __init__(self):
        # Menggunakan adjacency list untuk menyimpan graph undirected
        self.adj_list = {}

    def tambah_vertex(self, vertex):
        if vertex in self.adj_list:
            print(f"Vertex {vertex} sudah ada.")
            return
        self.adj_list[vertex] = []
        print(f"Vertex {vertex} berhasil ditambahkan.")

    def hapus_vertex(self, vertex):
        if vertex not in self.adj_list:
            print(f"Vertex {vertex} tidak ditemukan.")
            return
        
        # Menghapus semua edge yang terhubung ke vertex ini dari tetangganya
        for tetangga in self.adj_list[vertex]:
            self.adj_list[tetangga].remove(vertex)
            
        # Menghapus vertex dari dictionary
        del self.adj_list[vertex]
        print(f"Vertex {vertex} beserta seluruh edge-nya berhasil dihapus.")

    def tambah_edge(self, v1, v2):
        if v1 not in self.adj_list or v2 not in self.adj_list:
            print("Salah satu atau kedua vertex tidak ditemukan.")
            return
        if v2 in self.adj_list[v1]:
            print(f"Edge antara {v1} dan {v2} sudah ada.")
            return
            
        # Graph undirected menambahkan hubungan dua arah
        self.adj_list[v1].append(v2)
        self.adj_list[v2].append(v1)
        print(f"Edge antara {v1} dan {v2} berhasil ditambahkan.")

    def hapus_edge(self, v1, v2):
        if v1 not in self.adj_list or v2 not in self.adj_list:
            print("Salah satu atau kedua vertex tidak ditemukan.")
            return
        if v2 not in self.adj_list[v1]:
            print(f"Edge antara {v1} dan {v2} tidak ditemukan.")
            return
            
        self.adj_list[v1].remove(v2)
        self.adj_list[v2].remove(v1)
        print(f"Edge antara {v1} dan {v2} berhasil dihapus.")

    def tampilkan_graph(self):
        if not self.adj_list:
            print("Graph masih kosong.")
            return
        
        print("\nAdjacency List:")
        for vertex, tetangga in self.adj_list.items():
            print(f"{vertex} -> {tetangga}")

        # Membuat visualisasi gambar menggunakan networkx dan matplotlib
        G = nx.Graph(self.adj_list)
        pos = nx.spring_layout(G)
        plt.figure(figsize=(6, 4))
        nx.draw(G, pos, with_labels=True, node_color='lightblue', node_size=2000, font_weight='bold', font_size=12)
        plt.title("Visualisasi Graph")
        # Jendela gambar akan muncul, tutup jendela untuk melanjutkan program terminal
        plt.show()

    def dfs(self, start):
        if start not in self.adj_list:
            print(f"Vertex {start} tidak ditemukan.")
            return
            
        visited = set()
        stack = [start]
        hasil = []
        
        while stack:
            vertex = stack.pop()
            if vertex not in visited:
                visited.add(vertex)
                hasil.append(vertex)
                # Menambahkan tetangga ke stack secara terbalik untuk urutan traversal yang natural
                for tetangga in reversed(self.adj_list[vertex]):
                    if tetangga not in visited:
                        stack.append(tetangga)
                        
        print("Traversal DFS:", " -> ".join(hasil))

    def bfs(self, start):
        if start not in self.adj_list:
            print(f"Vertex {start} tidak ditemukan.")
            return
            
        visited = set([start])
        queue = deque([start])
        hasil = []
        
        while queue:
            vertex = queue.popleft()
            hasil.append(vertex)
            for tetangga in self.adj_list[vertex]:
                if tetangga not in visited:
                    visited.add(tetangga)
                    queue.append(tetangga)
                    
        print("Traversal BFS:", " -> ".join(hasil))

def main():
    graph = Graph()
    while True:
        print("\n=== MENU GRAPH ===")
        print("1. Tambah Vertex")
        print("2. Hapus Vertex")
        print("3. Tambah Edge")
        print("4. Hapus Edge")
        print("5. Tampilkan Graph")
        print("6. Traversal DFS")
        print("7. Traversal BFS")
        print("8. Quit")
        
        pilihan = input("Pilih menu (1-8): ")
        
        if pilihan == '1':
            v = input("Masukkan nama vertex baru: ")
            graph.tambah_vertex(v)
        elif pilihan == '2':
            v = input("Masukkan nama vertex yang akan dihapus: ")
            graph.hapus_vertex(v)
        elif pilihan == '3':
            v1 = input("Masukkan vertex asal: ")
            v2 = input("Masukkan vertex tujuan: ")
            graph.tambah_edge(v1, v2)
        elif pilihan == '4':
            v1 = input("Masukkan vertex asal: ")
            v2 = input("Masukkan vertex tujuan: ")
            graph.hapus_edge(v1, v2)
        elif pilihan == '5':
            graph.tampilkan_graph()
        elif pilihan == '6':
            start = input("Masukkan vertex awal untuk DFS: ")
            graph.dfs(start)
        elif pilihan == '7':
            start = input("Masukkan vertex awal untuk BFS: ")
            graph.bfs(start)
        elif pilihan == '8':
            print("Terima kasih telah menggunakan program Graph ini. Sampai jumpa!")
            break
        else:
            print("Pilihan tidak valid. Silakan coba lagi.")

if __name__ == "__main__":
    main()