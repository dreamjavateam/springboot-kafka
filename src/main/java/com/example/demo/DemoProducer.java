package com.example.demo;

import java.time.Instant;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
public class DemoProducer {

    private final KafkaTemplate<String, DemoMessage> kafkaTemplate;
    private final String topic;

    public DemoProducer(KafkaTemplate<String, DemoMessage> kafkaTemplate,
                        @Value("${app.topic}") String topic) {
        this.kafkaTemplate = kafkaTemplate;
        this.topic = topic;
    }

    public void send(String payload) {

        DemoMessage msg = new DemoMessage(
                UUID.randomUUID().toString(),   // id as String
                payload,                        // message
                Instant.now().toString()        // timestamp as String
        );
        kafkaTemplate.send(topic, msg.getId(), msg);

        System.out.println("📤 Sent JSON message -> " + msg);
    }
}
