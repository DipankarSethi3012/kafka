package com.demo.Producer;

import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
public class KafkaProducer {

    private final KafkaTemplate<String, String> kafkaTemplate; //key-object

    public KafkaProducer(KafkaTemplate<String, String> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }

    @PostMapping("/send")
    public String sendMessage(@RequestParam String message) {
        kafkaTemplate.send("my-topic", message);
        kafkaTemplate.send("dipankar-topic", message + " done");
        return "message sent: " + message;
    }

}

//Kafka-template is a spring boot class that allows you to easily send messages to the kafka topics.
//It's like a producer client already configured for you
//Internally it handles: Connecting to kafka broker, Serializing your data, Sending messaged async, Error handling + retries.
