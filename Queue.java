public class Queue extends CircularLinkedList{
    public void enqueue(int data){
        addLast(data);
    }
    
    public void dequeue(){
        if (head == null){
            System.out.println("Queue Kosong");
            return;
        }
        removeNode(head.data);
    }

}
