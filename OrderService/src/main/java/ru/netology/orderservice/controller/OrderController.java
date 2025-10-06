package ru.netology.orderservice.controller;

import jakarta.annotation.PostConstruct;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import ru.netology.orderservice.model.Order;
import ru.netology.orderservice.model.OrderItem;

import java.util.*;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/orders")
public class OrderController {

    private final List<Order> orders = new ArrayList<>();

    @PostConstruct
    public void init(){
        orders.add(new Order(100L,1L,1500.00,"RUB",
                Arrays.asList(
                        new OrderItem("Монитор", 1, 10_000.00),
                        new OrderItem("Клавиатура", 1, 1500.00))));

        orders.add(new Order(101L,1L,500.00,"RUB",
                Collections.singletonList(
                new OrderItem("Наушники", 1, 1000.00))));

        orders.add(new Order(102L,2L,3000.00,"RUB",
                Collections.singletonList(
                new OrderItem("Мышь", 1, 790.00)
        )));
    }

    @GetMapping("/by-user/{user}")
    public ResponseEntity<List<Order>> getOrdersByUser(@PathVariable Long user){
        List<Order> result = orders.stream()
                .filter(o -> Objects.equals(o.getUserId(), user))
                .collect(Collectors.toList());
        return ResponseEntity.ok(result);
    }
}
