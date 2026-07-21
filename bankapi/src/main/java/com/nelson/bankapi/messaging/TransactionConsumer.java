package com.nelson.bankapi.messaging;


import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

import com.nelson.bankapi.config.RabbitMQConfig;

@Component
public class TransactionConsumer {

    @RabbitListener(queues = RabbitMQConfig.TRANSACTION_QUEUE)
    public void receiveMessage(String message) {
        System.out.println("Received message: " + message);
        // Process the transaction message here
    }
}
