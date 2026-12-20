public class Stack extends CircularLinkedList {

    public boolean isEmpty() {
        return head == null;
    }

    public void push(int data) {
        addFirst(data);
    }

    public int pop() {
        if (isEmpty()) {
            System.out.println("Stack kosong");
            return -1;
        }
        int data = head.data;
        removeNode(data);     
        return data;
    }

    public int peek() {
        if (isEmpty()) {
            System.out.println("Stack kosong");
            return -1;
        }
        return head.data;
    }
}