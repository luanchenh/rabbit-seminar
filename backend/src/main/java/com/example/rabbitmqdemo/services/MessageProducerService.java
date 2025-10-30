package com.example.rabbitmqdemo.services;

import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.rabbitmqdemo.configs.RabbitMQConfig;

@Service
public class MessageProducerService {

    @Autowired
    private RabbitTemplate rabbitTemplate;

    public String send(String message) {
        this.rabbitTemplate.convertAndSend(RabbitMQConfig.DEMO_EXCHANGE, RabbitMQConfig.DEMO_ROUTING_KEY, message);
        return message;
    }
}