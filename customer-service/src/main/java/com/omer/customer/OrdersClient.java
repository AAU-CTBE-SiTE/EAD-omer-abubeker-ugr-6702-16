package com.omer.customer;

import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;
import org.springframework.web.client.RestClientException;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Component
public class OrdersClient {
    private final RestClient restClient;

    public OrdersClient(RestClient ordersRestClient) {
        this.restClient = ordersRestClient;
    }

    public List<OrderDto> getOrdersByCustomerId(Long customerId) {
        try {
            return restClient.get()
                    .uri("/api/orders/customer/{customerId}", customerId)
                    .retrieve()
                    .body(new ParameterizedTypeReference<List<OrderDto>>() {});
        } catch (RestClientException e) {
            throw new ResponseStatusException(HttpStatus.SERVICE_UNAVAILABLE,
                    "Orders service unavailable: " + e.getMessage());
        }
    }
}
