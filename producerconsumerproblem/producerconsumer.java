package producerconsumerproblem;
public class producerconsumer {
    public static void main(String[] args) {
        sharedresources shrsc = new sharedresources(3);
        Thread producer = new Thread(()->{
            try {
                for(int i=1;i<=6;i++){
                    shrsc.producer(i);
                }
                
            } catch (Exception e) {
                // TODO: handle exception
            }
        });
          Thread consumer = new Thread(()->{
            try {
                for(int i=1;i<=6;i++){
                    shrsc.consumer();
                }
                
            } catch (Exception e) {
                // TODO: handle exception
            }
        });
        producer.start();
        consumer.start();
    }
}
