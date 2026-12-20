public class MainDouble {
    public static void main(String[] args) {
        DoubleLinkedList list = new DoubleLinkedList();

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

        System.out.println("Tampil dari belakang:");
        list.displayReverse();

        list.removeNode(30);
        System.out.println("Setelah removeNode(30):");
        list.display();

        list.removeNode(99);
        System.out.println("Setelah removeNode(30):");
        list.display();
    }
}
