package com.maintena.maintena_backend.Repositories;

import org.springframework.data.repository.CrudRepository;

import com.maintena.maintena_backend.Entities.Orders;

import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

public interface OrdersRepository extends CrudRepository<Orders, Long>, JpaSpecificationExecutor<Orders> {
}
