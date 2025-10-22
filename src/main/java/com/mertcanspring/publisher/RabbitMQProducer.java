package com.mertcanspring.publisher;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

@Service
public class RabbitMQProducer {

    @Value("${rabbitmq.exchange.name}")
    private String exchange;
    @Value("${rabbitmq.routing.key}")
    private String routingKey;

    //ZamanlayiciServisGunluk params
    @Value("${rabbitmq.second.exchange.name}")
    private String gibRaporExchange;
    @Value("${rabbitmq.second.routing.key}")
    private String gibRaporRoutingKey;

    private static final Logger LOGGER = LoggerFactory.getLogger(RabbitMQProducer.class);

    @Autowired
    private RabbitTemplate rabbitTemplate;


    public void sendMassage (String message) {
        LOGGER.info(String.format("Massage sent -> %s", message));
        rabbitTemplate.convertAndSend(exchange, routingKey, message);
    }

    //ZamanlayiciServisGunluk sendMassage fonk.
    public void sendRaporMessage(String message) {
        LOGGER.info(String.format("Rapor oluşturma mesajı gönderildi -> %s", message));
        rabbitTemplate.convertAndSend(gibRaporExchange, gibRaporRoutingKey, message);
    }

}
