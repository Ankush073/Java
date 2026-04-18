package multithreading.runnableinterface;
public class Main {
    public static void main(String[] args) {
        System.out.println("Going inside main method:" + Thread.currentThread().getName());
        MultithreadingInterfaceLearning runobj = new MultithreadingInterfaceLearning();
        Thread thread = new Thread(runobj);
        thread.start();
        System.out.println("Finish Main Thread" + Thread.currentThread().getName());
    }
}
