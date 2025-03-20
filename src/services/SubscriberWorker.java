package services;

import models.Message;
import models.Topic;
import models.TopicSubscriber;

public class SubscriberWorker implements Runnable {
    private Topic topic;
    private TopicSubscriber topicSubscriber;

    public SubscriberWorker(Topic topic, TopicSubscriber topicSubscriber) {
        this.topic = topic;
        this.topicSubscriber = topicSubscriber;
    }

    public void run(){
        try{
            synchronized (topicSubscriber) {
                while(true){
                    int currOffset = topicSubscriber.getOffset().get();
                    while (currOffset >= topic.getMessages().size()) {
                        topicSubscriber.wait();
                    }
                    Message message = topic.getMessages().get(currOffset);
                    topicSubscriber.getSubscriber().consume(message);

                    topicSubscriber.getOffset().compareAndSet(currOffset, currOffset + 1);
                }
            }
        } catch (Exception e) {
            throw new RuntimeException(e);
        }

    }

    public void wakeUpIfNeeded() {
        synchronized (topicSubscriber) {
            topicSubscriber.notify();
        }
    }
}
