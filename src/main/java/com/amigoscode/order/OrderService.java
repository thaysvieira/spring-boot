package com.amigoscode.order;

import com.amigoscode.order.exception.OrderNotFoundException;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class OrderService {

    private final OrderRepository orderRepository;

    public OrderService(OrderRepository orderRepository) {
        this.orderRepository = orderRepository;
    }

    public List<Order> getAllOrders() {
        return orderRepository.findAll();
    }

    public Optional<Order> getOrderById(Long id) {
        Optional<Order> order = orderRepository.findById(id);
        if (order.isEmpty()) {
            throw new OrderNotFoundException(id);
        }
        return order;
    }

    public List<Order> getOrdersByStatus(String status) {
        return orderRepository.findByStatus(status);
    }

    public Order createOrder(Order order) {
        return orderRepository.save(order);
    }

    public void updateOrder(Long id, Order order) {
        Order existing = orderRepository.findById(id)
                .orElseThrow();

        existing.setDescription(order.getDescription());
        existing.setStatus(order.getStatus());
        existing.setTotalAmount(order.getTotalAmount());
        existing.setCustomerEmail(order.getCustomerEmail());
        existing.setOrderDate(order.getOrderDate());
        existing.setInternalNotes(order.getInternalNotes());

        orderRepository.save(existing);
    }

    public void deleteOrder(Long id) {
        if (orderRepository.findById(id).isEmpty()) {
            throw new OrderNotFoundException(id);
        }
        orderRepository.deleteById(id);
    }
}



