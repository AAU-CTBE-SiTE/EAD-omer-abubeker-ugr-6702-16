package com.craft.OrderService.repo;

import com.craft.OrderService.entity.Orders;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface OrderRepo extends JpaRepository<Orders, Long> {
    List<Orders> findByCustomerId(String customerId);
}
