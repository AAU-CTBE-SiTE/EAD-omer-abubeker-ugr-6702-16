package com.omer.aiqa;

import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Component;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.RestClient;
import org.springframework.web.client.RestClientException;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Component
public class ShopDataClient {

    private final RestClient customerClient;
    private final RestClient ordersClient;

    public ShopDataClient(RestClient customerRestClient, RestClient ordersRestClient) {
        this.customerClient = customerRestClient;
        this.ordersClient = ordersRestClient;
    }

    public CustomerDto getCustomer(Long id) {
        try {
            return customerClient.get().uri("/api/customers/{id}", id)
                    .retrieve().body(CustomerDto.class);
        } catch (HttpClientErrorException.NotFound e) {
            return null;
        } catch (RestClientException e) {
            throw unavailable("Customer service", e);
        }
    }

    public List<CustomerDto> getAllCustomers() {
        try {
            return customerClient.get().uri("/api/customers")
                    .retrieve().body(new ParameterizedTypeReference<List<CustomerDto>>() {});
        } catch (RestClientException e) {
            throw unavailable("Customer service", e);
        }
    }

    public List<OrderDto> getOrdersByCustomer(Long customerId) {
        try {
            return ordersClient.get().uri("/api/orders/customer/{id}", customerId)
                    .retrieve().body(new ParameterizedTypeReference<List<OrderDto>>() {});
        } catch (RestClientException e) {
            throw unavailable("Orders service", e);
        }
    }

    private ResponseStatusException unavailable(String name, Exception e) {
        return new ResponseStatusException(HttpStatus.SERVICE_UNAVAILABLE,
                name + " unavailable: " + e.getMessage());
    }
}
