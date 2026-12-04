package com.omer.aiqa;

import java.math.BigDecimal;
import java.util.List;

public record CustomerFacts(CustomerDto customer, int orderCount, BigDecimal totalSpent,
                            List<OrderDto> orders) {
}
