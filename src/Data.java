public class Data {
    private int data;
    boolean valueProduced = false;

    public synchronized void setData(int data) throws InterruptedException {
        while(valueProduced){
            wait();
        }
        System.out.println("Produce: " + data);
        this.data = data;
        valueProduced = true;
        notify();
    }

    public synchronized void getData() throws InterruptedException {
        while(!valueProduced){
            wait();
        }
        System.out.println("Consume: " + data);
        valueProduced = false;
        notify();
    }
}
