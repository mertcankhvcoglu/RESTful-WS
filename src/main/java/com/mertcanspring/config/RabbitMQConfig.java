package com.mertcanspring.config;

import org.springframework.amqp.core.Binding;
import org.springframework.amqp.core.BindingBuilder;
import org.springframework.amqp.core.Queue;
import org.springframework.amqp.core.TopicExchange;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class RabbitMQConfig {


    @Value("${rabbitmq.queue.name}")
    private String queue;
    // hardcode yapmamak için Value anotasyonuyla application.properties içinde tanımlandı.
    // Queue'nin adının application.properties'te tanımlanması ileride kuyruk adını değiştirmek veya yeniden kullanılabilirlik açısından kolaylık sağlıyor.

    @Value("${rabbitmq.exchange.name}")
    private String exchange;

    @Value("${rabbitmq.routing.key}")
    private String routingKey;

    //rabbitmq queue için bir spring bean oluştur
    @Bean
    public Queue queue() {

        return new Queue(queue);
    }

    // rabbitmq exchange için bir spring bean
    @Bean
    public TopicExchange exchange() {
        return new TopicExchange(exchange);
    }

    // exchange ile queue'yu bind ile bağla
    @Bean
    public Binding binding(){
        return BindingBuilder.bind(queue()).to(exchange()).with(routingKey);
    }

    // ZAMANLAYİCİ SERVİS 2 CONFIGLER

    @Value("${rabbitmq.second.queue.name}")
    private String secondQueue;
    @Value("${rabbitmq.second.exchange.name}")
    private String secondExchange;
    @Value("${rabbitmq.second.routing.key}")
    private String secondRoutingKey;

    @Bean
    public Queue gibRaporQueue(){
        return new Queue(secondQueue);
    }

    @Bean
    public TopicExchange gibRaporExchange(){
        return new TopicExchange(secondExchange);
    }

    @Bean
    public Binding gibRaporBinding(){
        return BindingBuilder.bind(gibRaporQueue()).to(gibRaporExchange()).with(secondRoutingKey);
    }
}
