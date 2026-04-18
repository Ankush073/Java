package producerconsumerproblem;
import java.util.*;

public class sharedresources {
    private Queue<Integer> sharedbuffer;
    private int buffer_size;
    
    public sharedresources(int buffer_size){
        sharedbuffer= new LinkedList<>();
        this.buffer_size=buffer_size;
    }
    public synchronized void producer(int item) throws Exception{
        while(sharedbuffer.size()==buffer_size){
            System.out.println("Buffer size is full.");
            wait();
        }
        sharedbuffer.add(item);
        System.out.println("Produce item is " + item);
        notifyAll();
    }
    public synchronized void consumer() throws Exception{
        while(sharedbuffer.isEmpty()){
            System.out.println("Buffer size is empty.");
            wait();
        }
        int item = sharedbuffer.poll();
        System.out.println("Consume item " + item);
        notifyAll();
    }
}
