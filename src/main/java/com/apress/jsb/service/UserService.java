package com.apress.jsb.service;

import com.apress.jsb.Entity.User;
import com.apress.jsb.Repository.UserRepo;
import com.apress.jsb.dto.UserRequest;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.stereotype.Service;

import java.util.Map;
import java.util.Objects;
import java.util.stream.Collectors;

@Service
public class UserService {

    private final UserRepo userRepo;
    private final ObjectMapper objectMapper;

    public UserService(UserRepo userRepo) {
        this.userRepo = userRepo;
        this.objectMapper = new ObjectMapper();
    }

    public User getUser(Long id) {
        return userRepo.findById(id).orElse(null);
    }

    public boolean createUser(User user) {
        try {
            userRepo.save(user);
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    public User updateUser(Long id, UserRequest request) {
        User existingUser = getUser(id);
        if (existingUser == null) {
            return null;
        }
        try {
            existingUser.setName(request.name());
            return userRepo.save(existingUser);
        } catch (Exception e) {
            return null;
        }
    }

    public boolean deleteUser(Long id) {
        User existingUser = getUser(id);
        if (existingUser == null) {
            return false;
        }
        try {
            userRepo.delete(existingUser);
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    public Map<String, String> toMap(User user) {
        Map<String, Object> objectMap = objectMapper.convertValue(user, new TypeReference<>() {});
        return objectMap.entrySet().stream()
                .collect(Collectors.toMap(
                        Map.Entry::getKey,
                        e -> Objects.toString(e.getValue(), "")
                ));
    }
}
