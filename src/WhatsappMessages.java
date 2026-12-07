import java.util.LinkedList;
import java.util.Queue;
public class WhatsappMessages {    public static void main(String[] args) {
//     Your friend is offline, so messages wait on the server
     Queue<String> messages = new LinkedList<>();
     messages.offer("Salaam!");
     messages.offer("Are you coming to class?");
     messages.offer("The lab starts at 10.");
     System.out.println("Messages waiting: " + messages.size());
//     Friend comes online: deliver in the same order they were sent
    String msg;
     while ((msg = messages.poll()) != null) {
     System.out.println("Delivered: " + msg);        }
     System.out.println("Is the queue empty? " + messages.isEmpty());    } }
