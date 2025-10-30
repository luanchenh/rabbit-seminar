package com.example.rabbitmqdemo.configs;

import org.springframework.amqp.core.Binding;
import org.springframework.amqp.core.BindingBuilder;
import org.springframework.amqp.core.Queue;
import org.springframework.amqp.core.TopicExchange;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;


@Configuration
@SuppressWarnings("unused")
public class RabbitMQConfig {

    public static final String DEMO_QUEUE = "message-queue";

    public static final String DEMO_EXCHANGE = "message-exchange";

    public static final String DEMO_ROUTING_KEY = "send.message";

    @Bean
    Queue messageQueue() {
        return new Queue(DEMO_QUEUE, true);
    }

    @Bean
    TopicExchange messageExchange() {
        return new TopicExchange(DEMO_EXCHANGE);
    }

    @Bean
    Binding sendBinding(Queue messageQueue, TopicExchange messageExchange) {
        return BindingBuilder.bind(messageQueue).to(messageExchange).with(DEMO_ROUTING_KEY);
    }
}