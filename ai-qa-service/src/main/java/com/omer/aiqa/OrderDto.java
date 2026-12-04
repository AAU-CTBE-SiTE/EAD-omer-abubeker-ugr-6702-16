package com.omer.aiqa;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import java.math.BigDecimal;

@JsonIgnoreProperties(ignoreUnknown = true)
public record OrderDto(Long id, Long customerId, String brand, String model, String category,
                       String specs, Integer quantity, BigDecimal price, String status,
                       String orderDate) {
}
