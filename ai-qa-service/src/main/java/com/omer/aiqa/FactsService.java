package com.omer.aiqa;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.math.BigDecimal;
import java.util.List;

@Service
public class FactsService {

    private final ShopDataClient dataClient;

    public FactsService(ShopDataClient dataClient) {
        this.dataClient = dataClient;
    }

    public CustomerFacts getFactsForCustomer(Long customerId) {
        CustomerDto customer = dataClient.getCustomer(customerId);
        if (customer == null) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Customer not found: " + customerId);
        }
        List<OrderDto> orders = dataClient.getOrdersByCustomer(customerId);
        BigDecimal total = orders.stream()
                .map(o -> o.price().multiply(BigDecimal.valueOf(o.quantity())))
                .reduce(BigDecimal.ZERO, BigDecimal::add);
        return new CustomerFacts(customer, orders.size(), total, orders);
    }
}
