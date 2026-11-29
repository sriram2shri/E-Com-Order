package com.example.ecom_order_service.Service;

import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.stereotype.Service;

import com.example.ecom_order_service.Dto.OrderCreatedEvent;

@Service 
public class AsyncOrderService {
    private final RabbitTemplate rabbitTemplate;

    public AsyncOrderService(RabbitTemplate rabbitTemplate){
        this.rabbitTemplate = rabbitTemplate;
    }

    public String placeOrders(Long id) {
        OrderCreatedEvent event = new OrderCreatedEvent(id,1L,1L,1);
        rabbitTemplate.convertAndSend(
            "order.exchange",
            "order.created",
            event
        );
        return "Async Order Placed Successfully";

    }


}
