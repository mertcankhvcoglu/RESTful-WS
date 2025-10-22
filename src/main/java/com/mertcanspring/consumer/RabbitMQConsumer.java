package com.mertcanspring.consumer;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Service;
import com.mertcanspring.repository.MukellefRepository;

import java.util.Random;

@Service
public class RabbitMQConsumer {

    private static final Logger LOGGER = LoggerFactory.getLogger(RabbitMQConsumer.class);
    private MukellefRepository mukellefRepository;
    private final Random random = new Random();

    @RabbitListener(queues = {"${rabbitmq.queue.name}"})
    public void consumeMukellefUpdateMessage(String message) {
        LOGGER.info(String.format("Recieved message: " + message));
    }

    @RabbitListener(queues = "${rabbitmq.second.queue.name}")
    public void consumeRaporMessage(String message) {
        LOGGER.info(String.format("Rapor oluşturulacak mükelled ID -> %s", message));
    }
}
