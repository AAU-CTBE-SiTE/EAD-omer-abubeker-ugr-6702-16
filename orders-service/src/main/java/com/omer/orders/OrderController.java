package com.omer.orders;

import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@RestController
@RequestMapping("/api/orders")
public class OrderController {

    private final OrderRepository repository;
    private final CustomerClient customerClient;

    public OrderController(OrderRepository repository, CustomerClient customerClient) {
        this.repository = repository;
        this.customerClient = customerClient;
    }

    @GetMapping
    public List<Order> getAll() {
        return repository.findAll();
    }

    @GetMapping("/{id}")
    public Order getById(@PathVariable Long id) {
        return repository.findById(id).orElseThrow(() ->
                new ResponseStatusException(HttpStatus.NOT_FOUND, "Order not found: " + id));
    }

    // Used by customer-service
    @GetMapping("/customer/{customerId}")
    public List<Order> getByCustomer(@PathVariable Long customerId) {
        return repository.findByCustomerId(customerId);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Order create(@Valid @RequestBody Order order) {
        customerClient.getCustomer(order.getCustomerId()); // inter-service call: orders -> customer
        order.setId(null);
        return repository.save(order);
    }

    @PutMapping("/{id}")
    public Order update(@PathVariable Long id, @Valid @RequestBody Order updated) {
        customerClient.getCustomer(updated.getCustomerId());
        Order existing = getById(id);
        existing.setCustomerId(updated.getCustomerId());
        existing.setBrand(updated.getBrand());
        existing.setModel(updated.getModel());
        existing.setCategory(updated.getCategory());
        existing.setSpecs(updated.getSpecs());
        existing.setQuantity(updated.getQuantity());
        existing.setPrice(updated.getPrice());
        existing.setStatus(updated.getStatus());
        return repository.save(existing);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {
        getById(id);
        repository.deleteById(id);
    }
}
