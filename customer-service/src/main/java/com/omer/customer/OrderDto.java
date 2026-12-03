package com.omer.customer;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public record OrderDto(Long id, Long customerId, String brand, String model, String category,
                       String specs, Integer quantity, BigDecimal price, String status,
                       LocalDateTime orderDate) {
}
