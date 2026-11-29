package com.example.ecom_order_service.Client.Config;

import java.beans.BeanProperty;

import org.springframework.amqp.core.Binding;
import org.springframework.amqp.core.BindingBuilder;
import org.springframework.amqp.core.DirectExchange;
import org.springframework.amqp.core.Queue;
import org.springframework.amqp.support.converter.JacksonJsonMessageConverter;
import org.springframework.amqp.support.converter.MessageConverter;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration 
public class RabbitMqConfig {
    public static final String Order_Exchange = "order.exchange";
    public static final String Inventory_Queue = "inventory.queue";
    public static final String Order_Routing_Key = "order.created";

    @Bean 
    public DirectExchange orderExchange(){
        return new DirectExchange(Order_Exchange);
    }

    @Bean
    public Queue inventoryQueue(){
        return new Queue(Inventory_Queue);
    }

    @Bean
    public Binding inventoryBinding(){
        return BindingBuilder
                             .bind(inventoryQueue())
                             .to(orderExchange())
                             .with(Order_Routing_Key);
    }

    @Bean
    public MessageConverter jacksonMessageConverter(){
        return new JacksonJsonMessageConverter();
    }
}
