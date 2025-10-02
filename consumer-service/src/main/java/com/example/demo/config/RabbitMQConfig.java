package com.example.demo.config;

import org.springframework.amqp.core.Queue;
import org.springframework.context.annotation.Configuration;

@Configuration
public class RabbitMQConfig {
	
    public static final String QUEUE_NAME = "DemoQueue";

    public Queue queue() {
    	return new Queue(QUEUE_NAME, false);
    }

}
