package sharedresources;
public class sharedresoureceslearning {
    boolean item_available=false;
    public synchronized void producer(){
        item_available=true;
        System.out.println("Code executed produces thread " +
            Thread.currentThread().getName()
        );
        System.out.println("Producer thred calling notify method");
        notifyAll();
    }
    public synchronized void consumer(){
        System.out.println("Code executed cosumer thread " +
            Thread.currentThread().getName()
        );
        while(!item_available){
            try {
                System.out.println("Thread "+
                    Thread.currentThread().getName()+
                    " is waiting now"
                );
                wait();
            } catch (Exception e) {
                // TODO: handle exception
            }
        }
        System.out.println("Item consummed"+
            Thread.currentThread().getName()
        );
    }
}
