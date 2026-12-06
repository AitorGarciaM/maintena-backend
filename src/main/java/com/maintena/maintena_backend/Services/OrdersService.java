package com.maintena.maintena_backend.Services;

import java.util.ArrayList;
import java.util.List;

import javax.management.RuntimeMBeanException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import com.maintena.maintena_backend.Repositories.EquipmentRepository;
import com.maintena.maintena_backend.Repositories.OrdersRepository;
import com.maintena.maintena_backend.Entities.Equipment;
import com.maintena.maintena_backend.Entities.Orders;
import com.maintena.maintena_backend.Exceptions.EquipmentNotFoundException;

@Service 
public class OrdersService {
  @Autowired
  OrdersRepository ordersRepository;
  EquipmentRepository equipmentRepository;

  public OrdersService(OrdersRepository ordersRepository, EquipmentRepository equipmentRepository) {
    this.ordersRepository = ordersRepository;
    this.equipmentRepository = equipmentRepository;
  }

  // Register new order.
  public Orders registerOrders(Orders order) {
    Long equipmentId = order.getEquipment() != null ? order.getEquipment().getId() : null;

    if(equipmentId == null) {
      throw new EquipmentNotFoundException(null);
    }

    Equipment equipment = equipmentRepository.findById(equipmentId).orElseThrow(() -> new EquipmentNotFoundException(equipmentId));

    order.setEquipment(equipment);

    return ordersRepository.save(order);
  }

  // Get equipment by ID.
  public Orders findOrdersById(Long id) {
    return ordersRepository.findById(id).orElseThrow(() -> new RuntimeException("The Order with id: " + id + " is not found"));
  }

  // Get all orders.
  public List<Orders> findAllOrders() {
    List<Orders> result = new ArrayList<>();
    ordersRepository.findAll().forEach(result::add);
    return result;
  }

  // Complete Order.
  public Orders completeOrder(Long id) {
    Orders completedOrder = findOrdersById(id);

    if(completedOrder.getCompletionDate() != null) {
      return completedOrder;
    }

    completedOrder.completeOrder();

    return ordersRepository.save(completedOrder);
  }

  // Cancel Order.
  public Orders cancelOrder(Long id, String cancelationReason) {
    Orders cancelatedOrders = findOrdersById(id);

    if(cancelatedOrders.getCancelationDate() != null) {
      return cancelatedOrders;
    }

    cancelatedOrders.cancelOrder(cancelationReason);

    return ordersRepository.save(cancelatedOrders);
  }
}
