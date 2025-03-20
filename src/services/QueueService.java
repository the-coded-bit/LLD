package services;

import models.ISubscriber;
import models.Message;
import models.Topic;
import models.TopicSubscriber;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

public class QueueService {
    private Map<String, TopicService> topicHandlers;

    public QueueService() {
        topicHandlers = new HashMap<>();
    }

    public Topic createTopic(String topicName) {
        Topic topic = new Topic(UUID.randomUUID().toString(), topicName);

        topicHandlers.put(topic.getTopicId(), new TopicService(topic));

        System.out.println("Created topic: " + topic.getTopicName());
        return topic;
    }

    public void subscribe(Topic topic, ISubscriber subscriber) {
        System.out.println(subscriber.getId() + " Subscribing to topic: " + topic.getTopicName());
        topic.addSubscriber(new TopicSubscriber(subscriber));
    }

    public void publishMessage(Topic topic, Message message) {
        topic.addMessage(message);
        System.out.println(message.getMessage() + " Published message to topic: " + topic.getTopicName());
        new Thread(() -> topicHandlers.get(topic.getTopicId()).publish()).start();
    }
}
