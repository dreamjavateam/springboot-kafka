package com.example.demo;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component
public class DemoConsumer {

    @KafkaListener(
            topics = "${app.topic}",
            groupId = "${spring.kafka.consumer.group-id}"
    )
    public void listen(DemoMessage message) {
        System.out.println("🔥 Consumed JSON -> " + message);
    }
}
