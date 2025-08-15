package com.apress.jsb.controller;

import com.apress.jsb.Entity.User;
import com.apress.jsb.dto.UserRequest;
import com.apress.jsb.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/users")
public class UserController {

    @Autowired
    private  UserService userService;



    @GetMapping("/{id}")
    public Map<String, Object> getUser(@PathVariable Long id) {
        User user = userService.getUser(id);
        if (user == null) {
            return Map.of(
                    "success", false,
                    "data", Map.of("message", "User not found")
            );
        }
        return Map.of(
                "success", true,
                "data", userService.toMap(user)
        );
    }

    @PostMapping("/add")
    public Map<String, Object> createUser(@RequestBody User user) {
        if (user == null || user.getName() == null || user.getName().isBlank()) {
            return Map.of(
                    "success", false,
                    "data", Map.of("message", "Bad Request")
            );
        }

        boolean created = userService.createUser(user);
        if (!created) {
            return Map.of(
                    "success", false,
                    "data", Map.of("message", "Failed to create user")
            );
        }

        return Map.of(
                "success", true,
                "data", userService.toMap(user)
        );
    }

    @PutMapping("/update/{id}")
    public Map<String, Object> updateUser(@PathVariable Long id,
                                          @RequestBody UserRequest request) {
        if (request == null || request.name() == null || request.name().isBlank()) {
            return Map.of(
                    "success", false,
                    "data", Map.of("message", "Bad Request")
            );
        }

        User updatedUser = userService.updateUser(id, request);
        if (updatedUser == null) {
            return Map.of(
                    "success", false,
                    "data", Map.of("message", "User not found")
            );
        }

        return Map.of(
                "success", true,
                "data", userService.toMap(updatedUser)
        );
    }

    @DeleteMapping("/del/{id}")
    public Map<String, Object> deleteUser(@PathVariable Long id) {
        boolean deleted = userService.deleteUser(id);
        if (!deleted) {
            return Map.of(
                    "success", false,
                    "data", Map.of("message", "User not found")
            );
        }

        return Map.of(
                "success", true,
                "data", Map.of("message", "User deleted successfully")
        );
    }
}
