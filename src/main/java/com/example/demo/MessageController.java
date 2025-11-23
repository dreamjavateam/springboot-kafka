package com.example.demo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/messages")
public class MessageController {

	@Autowired
	private DemoProducer producerService;

	@GetMapping("/send/{msg}")
	public String send(@PathVariable String msg) {
		producerService.send(msg);
		return "Sent: " + msg;
	}
}
