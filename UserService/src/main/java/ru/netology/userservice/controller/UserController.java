package ru.netology.userservice.controller;

import jakarta.annotation.PostConstruct;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import ru.netology.userservice.model.User;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@RestController
@RequestMapping("/api/users")
public class UserController {

    private final Map<Long, User> users = new ConcurrentHashMap<>();

    @PostConstruct
    public void init() {
        users.put(1L, new User(
                1L,
                "Колязин Андрей Владимирович",
                "г. Москва, ул. Пушкинская, д. 1",
                "+7 (999) 999-99-99",
                "andrei@example.com"));

        users.put(2L, new User(
                2L,
                "Иванов Иван Иванович",
                "г. Казань, ул. Кремлевская, д. 1",
                "+7 (967) 777-77-77",
                "ivan@example.com"));
    }
    @GetMapping("/{userId}")
    public ResponseEntity<User> getUser(@PathVariable Long userId) {
        User u = users.get(userId);
        if (u == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(u);
    }

}
