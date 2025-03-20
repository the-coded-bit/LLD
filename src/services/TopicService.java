package services;

import models.Topic;
import models.TopicSubscriber;

import java.util.HashMap;
import java.util.Map;

public class TopicService {
    private Topic topic;
    Map<String, SubscriberWorker> subscriberWorkersMap;

    public TopicService(Topic topic) {
        this.topic = topic;
        subscriberWorkersMap = new HashMap<>();
    }

    public void publish() {
        for(TopicSubscriber topicSubscriber: topic.getSubscribers()) {
            startSubscriberThreads(topicSubscriber);
        }
    }

    void startSubscriberThreads(TopicSubscriber topicSubscriber) {
        final String subscriberId = topicSubscriber.getSubscriber().getId();
        if(!subscriberWorkersMap.containsKey(subscriberId)) {
            SubscriberWorker subscriberWorker = new SubscriberWorker(topic, topicSubscriber);
            subscriberWorkersMap.put(subscriberId, subscriberWorker);

            new Thread(subscriberWorker).start();
        }
        SubscriberWorker subscriberWorker = subscriberWorkersMap.get(subscriberId);
        subscriberWorker.wakeUpIfNeeded();
    }
}
