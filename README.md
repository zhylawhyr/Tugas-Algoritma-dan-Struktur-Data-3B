# 📚 Struktur Data & Algoritma (Java)

Implementasi struktur data dan algoritma dasar yang ditulis dari nol menggunakan Java, tanpa memakai `java.util.LinkedList`, `Stack`, `Queue`, maupun `Collections.sort`.

## 🪪 Identitas

| | |
|---|---|
| 👤 **Nama** | Zhylalan Wahyu R. |
| 🔢 **NIM** | F1D02510137 |
| 🏫 **Kelas** | 3B |
| 👩‍🏫 **Dosen Pengampu** | Dr.Eng. Budi Irmawati, S.Kom., M.T. |

## 📁 Isi Repositori

| Isi | Keterangan |
|---|---|
| 💻 **Kode** | File `.java` berisi 8 topik: Singly, Doubly, dan Circular Linked List, Stack, Queue, Sorting, Searching, dan Binary Search Tree |
| ▶️ **Program Demo** | File `Main*.java`, tiap topik punya satu program demo yang bisa langsung dijalankan |
| 📝 **README** | `README.md`, penjelasan tiap topik, cara menjalankan, dan contoh hasil |
| 📷 **Screenshot** | Folder `screenshots/` berisi tampilan output tiap program |

Struktur folder:

```
.
├── BasLinkedList.java
├── DoubleLinkedList.java
├── CircularLinkedList.java
├── Stack.java
├── Queue.java
├── Sorting.java
├── Searching.java
├── BinaryTree.java
├── Node.java
├── NodeDouble.java
├── NodeCircular.java
├── TreeNode.java
├── Main.java
├── MainDouble.java
├── MainCircular.java
├── MainStack.java
├── MainQueue.java
├── MainSorting.java
├── MainSearching.java
├── MainTree.java
├── README.md
└── screenshots/
```

> 📌 Semua file berada dalam satu folder dan belum memakai `package`, jadi harus di-compile bersamaan.

## 🧩 Topik yang Dibahas

| No | Topik | Class | Program Demo | Fungsi |
|---|---|---|---|---|
| 1️⃣ | 🔗 **Singly Linked List** | `BasLinkedList`, `Node` | `Main` | Tiap node hanya menunjuk ke node berikutnya (`next`) |
| 2️⃣ | ↔️ **Doubly Linked List** | `DoubleLinkedList`, `NodeDouble` | `MainDouble` | Tiap node punya `next` dan `prev`, bisa ditampilkan dari belakang lewat `displayReverse()` |
| 3️⃣ | 🔁 **Circular Linked List** | `CircularLinkedList` | `MainCircular` | `tail.next` menunjuk kembali ke `head` sehingga membentuk lingkaran |
| 4️⃣ | 🥞 **Stack (LIFO)** | `Stack` | `MainStack` | `push`, `pop`, `peek`, `isEmpty`, elemen terakhir masuk keluar duluan |
| 5️⃣ | 🚶 **Queue (FIFO)** | `Queue` | `MainQueue` | `enqueue` dan `dequeue`, elemen pertama masuk keluar duluan |
| 6️⃣ | 🔃 **Sorting** | `Sorting` | `MainSorting` | Selection, Insertion, Shell, Merge, dan Quick Sort dengan penghitung `compare` dan `exchange` |
| 7️⃣ | 🔍 **Searching** | `Searching` | `MainSearching` | Binary search versi iteratif dan rekursif |
| 8️⃣ | 🌳 **Binary Search Tree** | `BinaryTree`, `TreeNode` | `MainTree` | `insert`, `search`, `inorder`, `preorder`, `postorder` |

### Operasi pada Linked List

Ketiga jenis linked list punya operasi yang sama:

- `addFirst(data)`, `addMiddle(data)`, `addLast(data)`, dan `addAt(index, data)`
- `removeNode(data)` untuk menghapus node pertama yang nilainya cocok
- `display()` untuk menampilkan isi list
- `size()` untuk menghitung jumlah node

## 🧬 Konsep yang Diterapkan

- 🧱 **Class Node terpisah** → `Node`, `NodeDouble`, `TreeNode`. Setiap struktur data tersusun dari objek node yang saling terhubung lewat referensi.
- 👶 **Inheritance (pewarisan)** → `Stack` dan `Queue` sama-sama `extends CircularLinkedList`, sehingga memakai ulang `addFirst`, `addLast`, dan `removeNode` tanpa menulis ulang.
- 🔄 **Rekursi** → dipakai pada `binaryRekursif`, `mergeSort`, `quickSort`, serta `insert` dan penelusuran pada `BinaryTree`.
- 📏 **Analisis efisiensi** → class `Sorting` dan `Searching` menyimpan penghitung `compare` (dan `exchange`) supaya jumlah operasinya bisa dibandingkan.
- 🛡️ **Penanganan kasus khusus** → list kosong, index tidak valid, `pop` pada stack kosong, dan `dequeue` pada queue kosong sudah ditangani.

Alur pewarisannya:

```
CircularLinkedList
├── Stack    (push = addFirst, pop = hapus head)
└── Queue    (enqueue = addLast, dequeue = hapus head)
```

## 📊 Perbandingan Algoritma Sorting

| Algoritma | Rata-rata | Terburuk | Catatan |
|---|---|---|---|
| Selection Sort | O(n²) | O(n²) | Jumlah pertukaran sedikit |
| Insertion Sort | O(n²) | O(n²) | Cepat untuk data hampir terurut |
| Shell Sort | tergantung gap | O(n²) dengan gap n/2 | Pengembangan insertion sort |
| Merge Sort | O(n log n) | O(n log n) | Butuh array tambahan |
| Quick Sort | O(n log n) | O(n²) | Pivot memakai elemen terakhir |

Binary search punya kompleksitas **O(log n)** dan datanya harus sudah terurut.

## ▶️ Cara Menjalankan

**Lewat VS Code:** buka salah satu file `Main*.java`, lalu klik **Run** di atas method `main`.

**Lewat terminal:**

```bash
javac *.java
java MainTree
```

Ganti `MainTree` dengan program demo lain sesuai topik:

| Topik | Perintah |
|---|---|
| 🔗 Singly Linked List | `java Main` |
| ↔️ Doubly Linked List | `java MainDouble` |
| 🔁 Circular Linked List | `java MainCircular` |
| 🥞 Stack | `java MainStack` |
| 🚶 Queue | `java MainQueue` |
| 🔃 Sorting | `java MainSorting` |
| 🔍 Searching | `java MainSearching` |
| 🌳 Binary Search Tree | `java MainTree` |

## 🕹️ Cara Pakai

Semua program demo menggunakan data yang sudah ditulis di dalam kode, jadi tidak perlu input apa pun. Cukup jalankan programnya, lalu hasilnya tampil di terminal ✅

Untuk mencoba data sendiri, ubah isi method `main` pada file `Main*.java` yang sesuai, misalnya angka pada `list.addLast(20)` atau isi array `data`.

## 🖨️ Contoh Output

**🌳 `MainTree`** (data: 50, 30, 70, 20, 40, 60, 80)

```
Inorder  : 20 30 40 50 60 70 80
Preorder : 50 30 20 40 70 60 80
Postorder: 20 40 30 60 80 70 50
Cari 40: true
Cari 99: false
```

**🔍 `MainSearching`** (data: 3, 9, 10, 27, 38, 43, 82)

```
Binary biasa   : index 5, compare: 2
Binary rekursif: index 5, compare: 2
Cari 99        : index -1 (tidak ada), compare: 3
```

## 📷 Screenshot

**🔗 Basic Linked List** (`Main`):

![BasicLinkedList](Screenshoots/1.%20BasLinkedList.png)

**↔️ Double Linked List** (`MainDouble`):

![DoubleLinkedList](Screenshoots/2.%20DoubleLinkedList.png)

**🔁 Circular Linked List** (`MainCircular`):

![CircularLinkedList](Screenshoots/3.%20CircularLinkedList.png)

**🥞 Stack** (`MainStack`):

![Stack](Screenshoots/4.%20Stack.png)

**🚶 Queue** (`MainQueue`):

![Queue](Screenshoots/5.%20Queue.png)

**🔍 Searching** (`MainSearching`):

![Searching](Screenshoots/6.%20Searching.png)

**🔃 Sorting** (`MainSorting`):

![Sorting](Screenshoots/7.%20Sorting.png)

**🌳 Binary Search Tree** (`MainTree`):

![Binary Search Tree](Screenshoots/8.%20Tree.png)
