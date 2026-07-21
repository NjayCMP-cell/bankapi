package com.nelson.bankapi.messaging;

import com.nelson.bankapi.config.RabbitMQConfig;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.stereotype.Component;

@Component
public class TransactionProducer {
    private final RabbitTemplate rabbitTemplate;

    public TransactionProducer(RabbitTemplate rabbitTemplate) {
        this.rabbitTemplate = rabbitTemplate;
    }
    public void sendTransaction(String message) {
        rabbitTemplate.convertAndSend(RabbitMQConfig.TRANSACTION_QUEUE, message);
    }
}