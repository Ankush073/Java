package multithreading.extendsthreadclass;
public class Main {
    public static void main(String[] args) {
        System.out.println("Going inside main method:" + Thread.currentThread().getName());
        multithreadinginterfacelearning thread = new multithreadinginterfacelearning();
        thread.start();
        System.out.println("Finish Main Thread" + Thread.currentThread().getName());
    }
}
