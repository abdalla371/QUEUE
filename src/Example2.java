public class Example2 {
    public static void main(String[] args) {
        CircularArrayQueue<String> q = new CircularArrayQueue<>(3);
        q.enqueue("A");
        q.enqueue("B");
        q.enqueue("C");
        // queue is full now
        q.printQueue();
        System.out.println("Removed: " + q.dequeue());
        q.enqueue("D");
        // goes to index 0 (wrap-around)
        q.printQueue();
        System.out.println("Size: " + q.size());    } }
