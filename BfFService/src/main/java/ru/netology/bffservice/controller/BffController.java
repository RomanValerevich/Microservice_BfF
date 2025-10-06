package ru.netology.bffservice.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestClientException;
import org.springframework.web.client.RestTemplate;
import ru.netology.bffservice.model.Order;

import ru.netology.bffservice.model.User;
import ru.netology.bffservice.model.UserProfile;

import java.util.Arrays;
import java.util.List;

@RestController
@RequestMapping("/api/site-bff")
public class BffController {

    @Autowired
    private RestTemplate restTemplate;

    private final String USER_URL = "http://localhost:8081/api/users/{userId}";
    private final String ORDER_URL = "http://localhost:8082/api/orders/by-user/{userId}";

    @GetMapping("/user/{userId}")
    public ResponseEntity<?> getUserProfile(@PathVariable Long userId) {
        try {
            ResponseEntity<User> userResp = restTemplate.getForEntity(USER_URL, User.class, userId);
            if (!userResp.getStatusCode().is2xxSuccessful() || userResp.getBody() == null) {
                return ResponseEntity.status(userResp.getStatusCode()).build();
            }
            User user = userResp.getBody();

            ResponseEntity<Order[]> orderResp = restTemplate.getForEntity(ORDER_URL, Order[].class, userId);
            List<Order> orders = orderResp.getBody() != null ? Arrays.asList(orderResp.getBody()) : List.of();

            UserProfile profile = new UserProfile(user, orders);
            return ResponseEntity.ok(profile);

        } catch (RestClientException e) {
            return ResponseEntity.status(HttpStatus.SERVICE_UNAVAILABLE)
                    .body("Ошибка при обращении к сервису" + e.getMessage());
        }

    }
}

