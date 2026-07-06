package com.example.product_management.controller;

import com.example.product_management.model.User;
import com.example.product_management.service.UserService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping("/users")
    public ResponseEntity<List<User>> findAllUsers(
            @RequestParam(required = false) String search) {

        List<User> users = userService.findAllUsers();

        if (search != null && !search.isBlank()) {

            users = users.stream()
                    .filter(user ->
                            user.getUsername()
                                    .toLowerCase()
                                    .contains(search.toLowerCase()))
                    .toList();

        }

        return ResponseEntity.ok(users);
    }

}