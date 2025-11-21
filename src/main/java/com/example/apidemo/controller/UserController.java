package com.example.apidemo.controller;

import com.example.apidemo.dto.UserRequest;
import com.example.apidemo.helper.ResponseHelper;
import com.example.apidemo.model.User;
import com.example.apidemo.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import jakarta.validation.Valid;

import java.util.List;
import java.util.Map;
import java.util.Optional;

@RestController
@RequestMapping("/users")
public class UserController {
    private final UserService userService;

    @Autowired
    private ResponseHelper responseHelper;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping
    public ResponseEntity<Map<String, Object>> getAllUsers() {
        List<User> users = userService.getAllUsers();

        return responseHelper.successList("Success",users,true,HttpStatus.OK.value());
    }

    @GetMapping("/{userId}")
    public ResponseEntity<?> getUserById(@PathVariable Long userId) {
        Optional<User> user = userService.getUserById(userId);
        if (user.isPresent()) {
            return ResponseEntity.ok(user.get());
        } else {
            return responseHelper.error("User not found", null, false, HttpStatus.NOT_FOUND.value());
        }
    }

    @PostMapping
    public ResponseEntity<?> createUser(@Valid @RequestBody UserRequest userRequest) {
        User user = new User();
        user.setName(userRequest.getName());
        user.setUsername(userRequest.getUsername());
        user.setEmail(userRequest.getEmail());
        user.setPhone(userRequest.getPhone());
        user.setWebsite(userRequest.getWebsite());

        User createdUser = userService.createUser(user);
        return responseHelper.success("Success",createdUser,true,HttpStatus.CREATED.value());
    }

    @PutMapping("/{userId}")
    public ResponseEntity<?> updateUser(@Valid @RequestBody UserRequest userRequest ,@PathVariable Long userId) {
        Optional<User> user = userService.getUserById(userId);

        if (user.isPresent()) {
            User existingUser = user.get();
            existingUser.setName(userRequest.getName());
            existingUser.setUsername(userRequest.getUsername());
            existingUser.setEmail(userRequest.getEmail());
            existingUser.setPhone(userRequest.getPhone());
            existingUser.setWebsite(userRequest.getWebsite());

            User updatedUser = userService.updateUser(userId, existingUser).get();
            return responseHelper.success("Success",updatedUser,true,HttpStatus.OK.value());
        } else {
            return responseHelper.error("User not found", null, false, HttpStatus.NOT_FOUND.value());

        }

    }

    @DeleteMapping("/{userId}")
    public ResponseEntity<?> deletedUser(@PathVariable Long userId) {
        Optional<User> user = userService.getUserById(userId);

        if (user.isPresent()) {
            userService.deleteUser(userId);
            return responseHelper.success("Success",null,true,HttpStatus.NO_CONTENT.value());
        } else {
            return responseHelper.error("User not found", null, false, HttpStatus.NOT_FOUND.value());

        }

    }

}
