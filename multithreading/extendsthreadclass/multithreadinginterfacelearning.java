package multithreading.extendsthreadclass;
public class multithreadinginterfacelearning extends Thread {
    @Override
    public void run(){
        System.out.println("code executed thread:" + Thread.currentThread().getName());
    }
}
