public class BasLinkedList {
    Node head;

    public int size() {
        int count = 0;
        Node current = head;
        while (current != null) {
            count++;
            current = current.next;
        }
        return count;
    }

    public void addAt(int index, int data) {
        if (index < 0 || index > size()) {
            System.out.println("Index tidak valid");
            return;
        }

        Node newNode = new Node(data);

        if (index == 0) {                 
            newNode.next = head;
            head = newNode;
            return;
        }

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

    public void display() {
        Node current = head;
        while (current != null) {
            System.out.print(current.data + " -> ");
            current = current.next;
        }
        System.out.println("null");
    }

    public void removeNode(int data) {
        if (head == null) return;

        if (head.data == data) {
            head = head.next;
            return;
        }

        Node current = head;
        while (current.next != null && current.next.data != data) {
            current = current.next;
        }
        if (current.next != null) {
            current.next = current.next.next;
        }
    }
}