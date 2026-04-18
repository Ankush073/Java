package multithreading.runnableinterface;
public class MultithreadingInterfaceLearning  implements Runnable{
    @Override
    public void run(){
        System.out.println("This is thread:" + Thread.currentThread().getPriority());
    }
}
