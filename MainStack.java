public class MainStack {
    public static void main(String[] args) {
        Stack stack = new Stack();

        stack.push(10);
        stack.push(20);
        stack.push(30);
        System.out.println("Setelah push 10, 20, 30:");
        stack.display();

        System.out.println("peek: " + stack.peek());

        System.out.println("pop: " + stack.pop());
        System.out.println("Setelah pop:");
        stack.display();

        System.out.println("pop: " + stack.pop());
        System.out.println("pop: " + stack.pop());
        stack.pop();   // sudah kosong
    }
}