import models.Message;
import models.Topic;
import models.UserSubscriber;
import services.QueueService;

import java.util.Queue;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) throws InterruptedException {
        final QueueService queue = new QueueService();
        final Topic topic1 = queue.createTopic("t1");
        final Topic topic2 = queue.createTopic("t2");
        final UserSubscriber sub1 = new UserSubscriber("sub1", 10000);
        final UserSubscriber sub2 = new UserSubscriber("sub2", 10000);
        queue.subscribe(topic1, sub1);
        queue.subscribe(topic1, sub2);

//        System.out.println(queue + "\n " + sub1 + "\n " + sub2);
        final UserSubscriber sub3 = new UserSubscriber("sub3", 5000);
        queue.subscribe(topic2, sub3);

        queue.publishMessage(topic1, new Message("m1"));
        queue.publishMessage(topic1, new Message("m2"));

        queue.publishMessage(topic2, new Message("m3"));

        Thread.sleep(15000);
        queue.publishMessage(topic2, new Message("m4"));
        queue.publishMessage(topic1, new Message("m5"));

//        queue.resetOffset(topic1, sub1, 0);
    }
}