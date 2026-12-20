public class MainQueue {
    public static void main(String[] args) {
        Queue queue = new Queue();

        queue.enqueue(10);
        queue.enqueue(20);
        queue.enqueue(30);
        System.out.println("Setelah enqueue 10, 20, 30:");
        queue.display();

        queue.dequeue();
        System.out.println("Setelah dequeue:");
        queue.display();

        queue.dequeue();
        queue.dequeue();
        System.out.println("Setelah semua dikeluarkan:");
        queue.display();

        queue.dequeue(); 
    }
}