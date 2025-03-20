package models;

public class UserSubscriber implements ISubscriber {
    private String id;
    private int sleepTimeInMillis;

    public UserSubscriber(String id, int sleepTimeInMillis) {
        this.id = id;
        this.sleepTimeInMillis = sleepTimeInMillis;
    }

    public String getId() {
        return id;
    }

    @Override
    public void consume(Message message) throws InterruptedException {
        System.out.println("UserSubscriber " + id + " started consuming: " + message.getMessage());
        Thread.sleep(sleepTimeInMillis);
        System.out.println("UserSubscriber " + id + " finished consuming: " + message.getMessage());
    }
}
