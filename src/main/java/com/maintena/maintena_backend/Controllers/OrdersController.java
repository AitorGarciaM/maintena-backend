package com.maintena.maintena_backend.Controllers;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.RestController;

import com.maintena.maintena_backend.DTOs.Responses.OrderResponse;
import com.maintena.maintena_backend.Entities.Orders;
import com.maintena.maintena_backend.Services.OrdersService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;



@CrossOrigin (origins = "http://localhost:5173")
@RestController
public class OrdersController {
  private final OrdersService ordersService;

  OrdersController(OrdersService ordersService) {
    this.ordersService = ordersService;
  }

  @GetMapping("/orders")
  public List<OrderResponse> getAllOrders(){
    return ordersService.findAllOrders().stream()
    .map(OrderResponse::fromEntity)
    .toList();
  }

  @GetMapping("/orders/{id}")
  public ResponseEntity<OrderResponse> getOrder(@PathVariable Long id) {
    Orders order = ordersService.findOrdersById(id);

    return ResponseEntity.ok(OrderResponse.fromEntity(order));
  }

  @PostMapping("/orders")
  public Orders creatOrder(@RequestBody Orders newOrder) {
      return ordersService.registerOrders(newOrder);
  }
}
