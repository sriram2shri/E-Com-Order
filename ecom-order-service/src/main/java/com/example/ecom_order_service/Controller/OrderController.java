package com.example.ecom_order_service.Controller;

import java.util.concurrent.ExecutionException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.ecom_order_service.Service.AsyncOrderService;
import com.example.ecom_order_service.Service.OrderService;

@RestController
@RequestMapping("/orders")
public class OrderController {
    private final OrderService orderService;
    private final AsyncOrderService asyncOrderService;
    public OrderController(OrderService orderService, AsyncOrderService asyncOrderService) {
        this.orderService = orderService;
        this.asyncOrderService = asyncOrderService;
    }

    @PostMapping("/{id}")
    public String placeOrders(@PathVariable Long id) throws ExecutionException, InterruptedException {
        return orderService.placeOrders(id);
    }
    
    @PostMapping("async/{id}")
    public String asyncPlaceOrders(@PathVariable Long id) throws ExecutionException,InterruptedException {
        return asyncOrderService.placeOrders(id);
    }
}



