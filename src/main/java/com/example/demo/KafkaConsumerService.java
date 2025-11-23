package com.example.demo;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class KafkaConsumerService {

	@KafkaListener(topics = "${app.topic}", groupId = "demo-group")
	public void listen(String message) {
		System.out.println("Received: " + message);
	}
}