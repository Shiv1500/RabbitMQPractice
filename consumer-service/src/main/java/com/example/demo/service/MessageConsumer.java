package com.example.demo.service;

import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Service;

import com.example.demo.config.RabbitMQConfig;

@Service
public class MessageConsumer {

	@RabbitListener(queues = RabbitMQConfig.QUEUE_NAME)
	public void recieveMessage(String message) {
		System.out.println("Received message: " + message);

	}
}
