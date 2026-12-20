public class Main {
    public static void main(String[] args) {
        BasLinkedList list = new BasLinkedList();

        System.out.println("=== PENAMBAHAN ===");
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

        System.out.println("\n=== PENGHAPUSAN ===");
        list.removeNode(30);
        System.out.println("Setelah removeNode:");
        list.display();

        list.removeNode(99);
        System.out.println("Setelah removeNode:");
        list.display();
    }
}