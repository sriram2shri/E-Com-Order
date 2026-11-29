package com.example.ecom_inventory_service.Listener;

import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

import com.example.ecom_inventory_service.Dto.OrderCreatedEvent;

@Component 
public class OrderCreatedListener {
    
    @RabbitListener(queues = "inventory.queue")
    public void AsyncOrderCreated(OrderCreatedEvent event){
        System.out.println("Received Order Created Event"+ event);
    }

}
