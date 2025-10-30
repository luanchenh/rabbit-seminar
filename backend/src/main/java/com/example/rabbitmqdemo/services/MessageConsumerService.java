package com.example.rabbitmqdemo.services;

import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Service;

@Service
public class MessageConsumerService {


    @RabbitListener(queues = "demo-queue")
    public void receive(String msg) {
        System.out.println("Message: " + msg);
    }

}