//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) throws InterruptedException {
        Data d = new Data();
        Producer producerThread = new Producer(d);
        Consumer consumerThread = new Consumer(d);

        producerThread.start();
        consumerThread.start();


//        producerThread.join();
//        consumerThread.join();
//
//        d.getData();
    }
}