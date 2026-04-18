package multithreading.monitorlock;
public class monitorlocklearning {
    public synchronized void task1(){
        try {
            System.out.println("Inside task 1");
            Thread.sleep(10000);
            
        } catch (Exception e) {
            // TODO: handle exception
        }
    }
    public void task2(){
        System.out.println("Inside task2 before synchronization");
        synchronized (this){
            System.out.println("Inside task2 after synchronization");
        }
    }
    public void task3(){
        System.out.println("Inside task3");
    }
}
