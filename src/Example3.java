public class Example3 {
    public static void main(String[] args) {
        CircularArrayQueue<Integer> q = new CircularArrayQueue<>(2);
        q.enqueue(1);
        q.enqueue(2);
        // full (capacity 2)
        q.enqueue(3);
        // expandCapacity() -> capacity 4
        q.enqueue(4);
        q.printQueue();
        System.out.println("Size: " + q.size());    } }