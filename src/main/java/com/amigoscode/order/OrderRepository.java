package com.amigoscode.order;

import com.amigoscode.customer.Customer;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;

// TODO: 12 - Create the OrderRepository class:
//  - Annotate with @Repository
//  - Add a private List<Order> field initialized with sample orders (use ArrayList)
//  - Add a private long nextId field starting at 4
//  - Implement these methods:
//    List<Order> findAll()
//    Optional<Order> findById(Long id)
//    List<Order> findByStatus(String status)
//    Order save(Order order) — sets the id and adds to the list
//    void update(Order order) — finds by id and updates fields
//    boolean deleteById(Long id) — removes from list
//  Hint: look at CustomerRepository for reference
@Repository
public class OrderRepository {
    private static final List<Order> orders = new ArrayList<>(
            List.of(
                    new Order(1L, "chocolate", "available", 34, "customer@email.com", LocalDate.of(2026, 9, 2), "Need more of it"),
                    new Order(2L, "milk", "available", 22, "customer2@email.com", LocalDate.of(2026, 9, 3), "NA"),
                    new Order(3L, "coffee", "available", 55, "customer3@email.com", LocalDate.of(2026, 9, 4), "Need to be more intense")
            ));
    private long nextId = 4;

    List<Order> findAll() {
        return orders;
    }

    Optional<Order> findById(Long id) {
        return  orders.stream().filter(order -> order.getId().equals(id)).findFirst();
    }

    List<Order> findByStatus(String status){
        return orders.stream().filter(order -> order.getStatus().equals(status)).toList();
    }
    Order save(Order order){
        order.setId(nextId++);
        orders.add(order);
        return order;
    }
    void update(Order order){
     findById(order.getId()).ifPresent(existing -> {
         existing.setDescription(order.getDescription());
         existing.setStatus(order.getStatus());
         existing.setTotalAmount(order.getTotalAmount());
         existing.setCustomerEmail(order.getCustomerEmail());
         existing.setOrderDate(order.getOrderDate());
         existing.setInternalNotes(order.getInternalNotes());
     });
    }

    boolean deleteById(Long id){
       return orders.removeIf(order->order.getId().equals(id));
    }
}
