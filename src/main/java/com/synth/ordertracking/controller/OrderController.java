package com.synth.ordertracking.controller;

import com.synth.ordertracking.dto.CreateOrderRequest;
import com.synth.ordertracking.dto.OrderResponse;
import com.synth.ordertracking.dto.UpdateStatusRequest;
import com.synth.ordertracking.entity.Order;
import com.synth.ordertracking.service.OrderService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/orders")
public class OrderController {

    private final OrderService orderService;

    public OrderController(OrderService orderService) {
        this.orderService = orderService;
    }

    @PostMapping
    public ResponseEntity<OrderResponse> createOrder(@Valid @RequestBody CreateOrderRequest request) {
        Order order = orderService.createOrder(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(OrderResponse.from(order));
    }

    @GetMapping("/{orderCode}")
    public ResponseEntity<OrderResponse> getOrder(@PathVariable String orderCode) {
        Order order = orderService.getByCode(orderCode);
        return ResponseEntity.ok(OrderResponse.from(order));
    }

    @PatchMapping("/{orderCode}/status")
    public ResponseEntity<OrderResponse> updateStatus(
            @PathVariable String orderCode,
            @Valid @RequestBody UpdateStatusRequest request) {
        Order order = orderService.updateStatus(orderCode, request);
        return ResponseEntity.ok(OrderResponse.from(order));
    }
}
