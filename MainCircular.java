public class MainCircular {
    public static void main(String[] args) {
        CircularLinkedList list = new CircularLinkedList();

        list.addLast(20);
        list.addLast(30);
        System.out.println("Awal :");
        list.display();

        list.addFirst(10);
        System.out.println("Setelah addFirst:");
        list.display();

        list.addMiddle(99);
        System.out.println("Setelah addMiddle:");
        list.display();

        list.addLast(40);
        System.out.println("Setelah addLast:");
        list.display();

        list.removeNode(30);
        System.out.println("Setelah removeNode:");
        list.display();

        System.out.println("tail.next = " + list.tail.next.data
                + ", head = " + list.head.data);
    }
}