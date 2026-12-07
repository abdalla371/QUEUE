import java.util.LinkedList;
import java.util.Queue;
public class NumberQueue {    public static void main(String[] args) {
    Queue<Integer> numbers = new LinkedList<>();
    numbers.add(5);
    numbers.add(10);
    numbers.add(15);
    numbers.add(20);
    System.out.println("Queue: " + numbers);
    // Remove two numbers from the front
    int a = numbers.remove();
    int b = numbers.remove();
    System.out.println("Removed: " + a + " and " + b);
    numbers.add(25);
    // joins the rear
    System.out.println("Queue: " + numbers);
    // Add up what is left (empties the queue)
    int sum = 0;
    while (!numbers.isEmpty()) {
        sum += numbers.remove();
    }        System.out.println("Sum of remaining: " + sum);    } }
