package com.FitnessTracker.ServerSide.controller;

import com.FitnessTracker.ServerSide.DTO.ActivityLogDTO;
import com.FitnessTracker.ServerSide.DTO.LoginDTO;
import com.FitnessTracker.ServerSide.DTO.UserDTO;
import com.FitnessTracker.ServerSide.entity.User;
import com.FitnessTracker.ServerSide.service.UserService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@RestController
@RequestMapping("/api/users")
public class UserController {

    Logger logger = LoggerFactory.getLogger(UserController.class);

    @Autowired
    private UserService userService;

    @GetMapping
    public List<UserDTO> getAllUsers() {
        return userService.getAllUsers();
    }

    @PostMapping
    public UserDTO createUser(@RequestBody User user) {
        UserDTO userDTO = userService.createUser(user);
        if (user == null) {
            logger.warn("User creation failed: User ID already exists");
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "User ID already exists");
        }
        return userDTO;
    }

    @GetMapping("/{id}")
    public UserDTO getUser(@PathVariable Long id) {
        logger.info("Fetching user with ID: {}", id);
        return userService.getUserById(id);
    }

    @DeleteMapping("/{userId}")
    public void deleteUser(@PathVariable String userId) {
        logger.info("Deleting user with ID: {}", userId);
        userService.deleteUser(userId);
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody LoginDTO loginDTO) {
        logger.info("Attempting login for email: {}", loginDTO.getEmail());
        UserDTO user = userService.findByEmail(loginDTO.getEmail());
        if (user != null && user.getPassword().equals(loginDTO.getPassword())) {
            return ResponseEntity.ok(user);
        }
        return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Invalid credentials");
    }

    @GetMapping("/activity-logs/{userId}")
    public List<ActivityLogDTO> getActivityLogs(@PathVariable String userId) {
        return userService.getActivityLogs(userId);
    }
}
