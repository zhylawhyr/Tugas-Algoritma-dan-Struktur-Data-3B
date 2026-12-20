public class DoubleLinkedList {
    NodeDouble head;
    NodeDouble tail;

    public int size(){
        int count = 0;
        NodeDouble current = head;
        while (current != null){
            count++;
            current = current.next;
        }
        return count;
    }

    // =====PENAMBAHAN======
    public void addAt(int index, int data){
        if (index < 0 || index > size()){
            System.out.println("Index x");
            return ;
        }

        NodeDouble newNode = new NodeDouble(data);

        // 1. list kosong
        if (head == null) {
            head = tail = newNode;
            return;
        }

        // 2. di depan
        if (index == 0) {
            newNode.next = head;
            head.prev = newNode;
            head = newNode;
            return;
        }

        // 3. di belakang
        if (index == size()) {
            newNode.prev = tail;
            tail.next = newNode;
            tail = newNode;
            return;
        }

        // 4. di tengah: berhenti di node yang SEDANG menempati index tsb
        NodeDouble current = head;
        for (int i = 0; i < index; i++) {
            current = current.next;
        }
        newNode.prev = current.prev;
        newNode.next = current;
        current.prev.next = newNode;
        current.prev = newNode;
    }

    public void addFirst(int data)  { addAt(0, data); }
    public void addMiddle(int data) { addAt(size() / 2, data); }
    public void addLast(int data)   { addAt(size(), data); }

    public void display() {
        NodeDouble current = head;
        System.out.print("null <-> ");
        while (current != null) {
            System.out.print(current.data + " <-> ");
            current = current.next;
        }
        System.out.println("null");
    }

    public void displayReverse() {
        NodeDouble current = tail;
        System.out.print("null <-> ");
        while (current != null) {
            System.out.print(current.data + " <-> ");
            current = current.prev;
        }
        System.out.println("null");
    }

    // ========== PENGHAPUSAN ==========

    public void removeNode(int data) {
        NodeDouble current = head;
        while (current != null && current.data != data) {
            current = current.next;
        }
        if (current == null) return;

        if (current.prev != null) current.prev.next = current.next;
        else head = current.next;

        if (current.next != null) current.next.prev = current.prev;
        else tail = current.prev;
    }
}


