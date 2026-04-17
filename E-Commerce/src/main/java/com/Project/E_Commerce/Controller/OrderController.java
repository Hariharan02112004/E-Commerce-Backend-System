package com.Project.E_Commerce.Controller;

import com.Project.E_Commerce.Model.DTO.OrderRequest;
import com.Project.E_Commerce.Model.DTO.OrderResponse;
import com.Project.E_Commerce.Service.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@CrossOrigin
@RequestMapping("/api")
public class OrderController {
    @Autowired
    private OrderService orderService;

    @PostMapping("/orders/place")
    public ResponseEntity<OrderResponse> placeOrder(@RequestBody OrderRequest orderRequest) {
        OrderResponse  response=orderService.placeOrder(orderRequest);
        return new  ResponseEntity<>(response, HttpStatus.CREATED);

    }

    @GetMapping("/orders")
    public ResponseEntity<List<OrderResponse>> getAllOrders() {
        List<OrderResponse> orderResponse = orderService.getAllOrderResponse();
        return new ResponseEntity<>(orderResponse, HttpStatus.OK);
    }
}
