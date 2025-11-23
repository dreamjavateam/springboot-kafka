package com.example.demo;

public class DemoMessage {

	private String id;
	private String payload;
	private String timestamp;

	public DemoMessage() {
	}

	public DemoMessage(String id, String payload, String timestamp) {
		this.id = id;
		this.payload = payload;
		this.timestamp = timestamp;
	}

	// getters + setters

	@Override
	public String toString() {
		return "DemoMessage{id='%s', payload='%s', timestamp='%s'}".formatted(id, payload, timestamp);
	}

	public String getId() {
		return id;
	}

	public void setId(String id) {
		this.id = id;
	}

	public String getPayload() {
		return payload;
	}

	public void setPayload(String payload) {
		this.payload = payload;
	}

	public String getTimestamp() {
		return timestamp;
	}

	public void setTimestamp(String timestamp) {
		this.timestamp = timestamp;
	}

}
