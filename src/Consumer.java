public class Consumer extends Thread {
    private Data data;

    public Consumer(Data data) {
        this.data = data;
    }

    public void run() {
       while (true) {
           try {
               data.getData();
               Thread.sleep(3000);
           } catch (InterruptedException e) {
               throw new RuntimeException(e);
           }
       }
    }
}
