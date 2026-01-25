package queue;

public class App {
    public static void main(String[] args) {
        Queue myQueue = new Queue(7);

        myQueue.printQueue();
        myQueue.enqueue(6);
        System.out.println();
        myQueue.printQueue();
        myQueue.dequeue();
        System.out.println();
        myQueue.printQueue();
        System.out.println();
        myQueue.dequeue();
        System.out.println();
        myQueue.printQueue();
    }
}
