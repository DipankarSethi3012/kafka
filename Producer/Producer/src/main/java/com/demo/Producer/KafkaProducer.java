package com.demo.Producer;

import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
public class KafkaProducer {

    private final KafkaTemplate<String, RiderLocation> kafkaTemplate; //key-object

    public KafkaProducer(KafkaTemplate<String, RiderLocation> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }

    @PostMapping("/send")
    public String sendMessage(@RequestParam String message) {
//        kafkaTemplate.send("my-topic", message);
        RiderLocation riderLocation = new RiderLocation("124", 28.61, 7.32);
        kafkaTemplate.send("dipankar-topic", "2",riderLocation);
        return "message sent: " + riderLocation.toString();
    }

}

//Kafka-template is a spring boot class that allows you to easily send messages to the kafka topics.
//It's like a producer client already configured for you
//Internally it handles: Connecting to kafka broker, Serializing your data, Sending messaged async, Error handling + retries.
