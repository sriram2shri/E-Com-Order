package com.example.ecom_order_service.Service;

import org.springframework.amqp.rabbit.connection.CorrelationData;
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
        CorrelationData correlationData = new CorrelationData("order-1");
        rabbitTemplate.convertAndSend(
            "order.exchange",
            "order.created",
            event,
            correlationData
        );
        correlationData.getFuture().whenComplete((confirm,ex) ->{
        if(ex !=null){
            System.out.println("Publish failed: "+ex.getMessage());
        }
        else if(confirm.ack()){
            System.out.println("Message confirmed by Rabbitmq");
        }
        else{
            System.out.println("Message NACK: "+ confirm.reason());
        }
    }
    );
    return "Async Order Placed Successfully";
    }


}
