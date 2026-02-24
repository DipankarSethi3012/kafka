package com.Consumer;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component
public class KafkaConsumer {

    @KafkaListener(topics = "my-topic", groupId = "my-new-group")
    public void listen(String message) {
        System.out.println("Received message 1: " + message);
    }

//    @KafkaListener(topics = "dipankar-topic", groupId = "my-new-group")
//    public void listen2(RiderLocation message) {
//        System.out.println("Received message 2: " + message);
//    }

    @KafkaListener(topics = "dipankar-topic", groupId = "my-new-group-rider")
    public void listenToRider(RiderLocation riderLocation) {
        System.out.println("Received location: " + riderLocation.getRiderId());
    }
}
