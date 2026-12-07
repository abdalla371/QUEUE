import java.util.EmptyStackException;

public class CircularArrayQueueu<T> {
    private final static int DEFAULT_CAPACITY=4;
    private int front,rear,count;
    private T[] queue;
    public CircularArrayQueueu(int initialCapacity){
        front=rear=count=0;
        queue=(T[]) new Object[initialCapacity];
    }
    public CircularArrayQueueu(){
        this(DEFAULT_CAPACITY);
    }
    //ENQUEU
    public void enqueue(T element){
        if(size()== queue.length) expandCapacity();
        queue[rear]=element;
        rear=(rear+1)% queue.length;
        count++;
    }
    //EXPANDCAPACITY
    private void expandCapacity(){
        T[] larger=(T[]) new Object[queue.length*2];
        for(int scan=0;scan<count;scan++){
            larger[scan]=queue[front];
            front=(front+1)% queue.length;
        }
        front=0;
        rear=count;
        queue=larger;
    }
    //ISEMPTY
    public boolean isEmpty(){
        return count==0;
    }
    //SIZE
    public int size(){
        return count;
    }
    //FIRST
    public T first()throws EmptyStackException {
        if(isEmpty()) throw new EmptyStackException();
        return queue[front];
    }
    //DEQUEUE
    public T dequeue()throws EmptyStackException {
        if(isEmpty()) throw new EmptyStackException();
        T removedElement=queue[front];
        queue[front]=null;
        front=(front+1)% queue.length;
        count--;
        return removedElement;
    }
    //PRINTQUEUE
    public void printQueue()throws EmptyStackException {
        if(isEmpty()) throw new EmptyStackException();
        int index=front;
        for(int i=0;i<count;i++){
            System.out.print(queue[index]+"  ");
            index=(front+1)% queue.length;
        }
    }
}
