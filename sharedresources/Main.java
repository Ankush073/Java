package sharedresources;
public class Main {
    public static void main(String[] args) {
        sharedresoureceslearning obj = new sharedresoureceslearning();
        Thread prodThread = new Thread(() -> {
            try {
                Thread.sleep(5000);
            } catch (Exception e) {
                // TODO: handle exception
            }
            obj.producer();});
        Thread conThread = new Thread(()-> {obj.consumer();});
        prodThread.start();
        conThread.start();
    }
    
}
