public class CircularLinkedList {
    Node head;
    Node tail;

    public int size() {
        if (head == null) return 0;
        int count = 1;
        Node current = head.next;
        while (current != head) {      
            count++;
            current = current.next;
        }
        return count;
    }

    // ========== PENAMBAHAN ==========

    public void addAt(int index, int data) {
        if (index < 0 || index > size()) {
            System.out.println("Index tidak valid");
            return;
        }

        Node newNode = new Node(data);

        // 1. list kosong: menunjuk ke dirinya sendiri
        if (head == null) {
            head = tail = newNode;
            newNode.next = head;
            return;
        }

        // 2. di depan
        if (index == 0) {
            newNode.next = head;
            head = newNode;
            tail.next = head;          // tail harus menunjuk ke head baru
            return;
        }

        // 3. di belakang
        if (index == size()) {
            newNode.next = head;       // node baru menunjuk balik ke head
            tail.next = newNode;
            tail = newNode;
            return;
        }

        // 4. di tengah 
        Node current = head;
        for (int i = 0; i < index - 1; i++) {
            current = current.next;
        }
        newNode.next = current.next;
        current.next = newNode;
    }

    public void addFirst(int data)  { addAt(0, data); }
    public void addMiddle(int data) { addAt(size() / 2, data); }
    public void addLast(int data)   { addAt(size(), data); }

    // ========== MENAMPILKAN ==========

    public void display() {
    if (head == null) {
        System.out.println("kosong");
        return;
    }
    Node current = head;
    do {
        System.out.print(current.data + " -> ");
        current = current.next;
    } while (current != head);
    System.out.println(head.data);   
}

    // ========== PENGHAPUSAN ==========

    public void removeNode(int data) {
        if (head == null) return;

        // hapus head
        if (head.data == data) {
            if (head == tail) {        
                head = tail = null;
            } else {
                head = head.next;
                tail.next = head;
            }
            return;
        }

        Node current = head;
        while (current.next != head && current.next.data != data) {
            current = current.next;
        }

        if (current.next != head) {
            if (current.next == tail) tail = current;   
            current.next = current.next.next;
        }
    }
}