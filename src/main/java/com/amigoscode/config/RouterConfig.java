package com.amigoscode.config;

import com.amigoscode.order.Order;
import com.amigoscode.order.OrderService;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.function.RouterFunction;
import org.springframework.web.servlet.function.RouterFunctions;
import org.springframework.web.servlet.function.ServerResponse;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

// TODO: 18 - Create a functional endpoint:
//  - Annotate this class with @Configuration
//  - Create a @Bean method that returns RouterFunction<ServerResponse>
//  - Define a GET route for "/api/v1/orders/summary"
//  - Return a JSON response with a Map containing:
//    "totalOrders" -> 42
//    "pendingOrders" -> 5
//  Example:
//    @Bean
//    public RouterFunction<ServerResponse> orderRoutes() {
//        return RouterFunctions.route()
//                .GET("/api/v1/orders/summary", request ->
//                        ServerResponse.ok().body(Map.of(
//                                "totalOrders", 42,
//                                "pendingOrders", 5
//                        )))
//                .build();
//    }
@Configuration
public class RouterConfig {
    private List<Order>  orders = new ArrayList<>(
            List.of(
                    new Order(1L, "chocolate", "available", 34, "customer@email.com", LocalDate.of(2026, 9, 2), "Need more of it"),
                    new Order(2L, "milk", "available", 22, "customer2@email.com", LocalDate.of(2026, 9, 3), "NA"),
                    new Order(3L, "coffee", "available", 55, "customer3@email.com", LocalDate.of(2026, 9, 4), "Need to be more intense")
            ));

    @Bean
    public RouterFunction<ServerResponse> orderRoutes() {
        return RouterFunctions.route()
                .GET("/api/v1/orders/summary", request ->
                        ServerResponse.ok().body(Map.of(
                                "totalOrders", 42,
                                "pendingOrders", 5
                        )))
                .build();
    }
    @Bean
    public RouterFunction<ServerResponse> orderRoutesSecond() {
        return RouterFunctions.route()
                .GET("/api/v1/orders/list", request ->
                        ServerResponse.ok().body(orders))
                .build();
    }
}
