package com.example.apidemo.service;

import com.example.apidemo.model.User;
import jakarta.annotation.PostConstruct;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;
import java.util.stream.Collectors;

@Service
public class UserService {
    private final Map<Long, User> users = new ConcurrentHashMap<>();
    private final AtomicLong idGenerator = new AtomicLong();

    @PostConstruct
    public void initializeSampleUsers() {
        addUser(new User(1L, "user no1", "u_n1", "user_1@demo.com", "083-444-5555", "www.user1.com"));
        addUser(new User(2L, "user no2", "u_n2", "user_2@demo.com", "092-654-9875", "www.user2.com"));
        addUser(new User(3L, "user no3", "u_n3", "user_3@demo.com", "083-469-9521", "www.user3.com"));
        idGenerator.set(3L);
    }

    public List<User> getAllUsers() {
        return new ArrayList<>(users.values());
    }

    public Optional<User> getUserById(Long id) {
        return Optional.ofNullable(users.get(id));
    }

    public User createUser(User user) {
        Long newId = idGenerator.incrementAndGet();
        user.setId(newId);
        users.put(newId, user);
        return user;
    }

    public Optional<User> updateUser(Long id, User user) {
        if (users.containsKey(id)) {
            user.setId(id);
            users.put(id, user);
            return Optional.of(user);
        }
        return Optional.empty();
    }

    public boolean deleteUser(Long id) {
        return users.remove(id) != null;
    }

    private void addUser(User user) {
        users.put(user.getId(), user);
    }
}

